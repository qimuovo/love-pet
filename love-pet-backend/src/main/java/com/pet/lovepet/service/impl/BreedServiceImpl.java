package com.pet.lovepet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pet.lovepet.model.entity.Breed;
import com.pet.lovepet.model.entity.Category;
import com.pet.lovepet.model.vo.BreedVO;
import com.pet.lovepet.service.BreedService;
import com.pet.lovepet.mapper.BreedMapper;
import com.pet.lovepet.service.CategoryService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author 29358
* @description 针对表【t_breed(宠物品种百科表)】的数据库操作Service实现
* @createDate 2025-06-05 20:01:12
*/
@Service
public class BreedServiceImpl extends ServiceImpl<BreedMapper, Breed>
    implements BreedService{

    @Resource
    private CategoryService categoryService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<BreedVO> getBreedVOS(List<Breed> breeds) {
        return breeds.stream().map(breed -> {
            BreedVO breedVO = new BreedVO();
            BeanUtils.copyProperties(breed, breedVO);
            // 获取分类名称
            Category category = categoryService.getById(breed.getCategoryId());
            breedVO.setCategory(category.getCode());
            // 获取体型名称
            Category sizeCategory = categoryService.getById(breed.getSizeId());
            breedVO.setSize(sizeCategory.getCode());
            // 是否适合新手
            breedVO.setBeginner(breed.getBeginner() == 1);
            // 将careTip json转换为List
            try {
                breedVO.setCareTip(objectMapper.readValue(breed.getCareTip(), new TypeReference<List<String>>() {}));
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            return breedVO;
        }).collect(Collectors.toList());
    }
}




