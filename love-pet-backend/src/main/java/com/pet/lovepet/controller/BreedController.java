package com.pet.lovepet.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pet.lovepet.common.BaseResponse;
import com.pet.lovepet.common.ResultUtils;
import com.pet.lovepet.exception.ErrorCode;
import com.pet.lovepet.exception.ThrowUtils;
import com.pet.lovepet.model.dto.BreedDTO;
import com.pet.lovepet.model.entity.Breed;
import com.pet.lovepet.model.entity.Category;
import com.pet.lovepet.model.entity.CategoryItem;
import com.pet.lovepet.model.vo.BreedVO;
import com.pet.lovepet.service.BreedService;
import com.pet.lovepet.service.CategoryItemService;
import com.pet.lovepet.service.CategoryService;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/breed")
public class BreedController {

    @Resource
    private BreedService breedService;
    @Resource
    private CategoryService categoryService;
    @Resource
    private CategoryItemService categoryItemService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping
    public BaseResponse<Boolean> createBreed(@RequestBody BreedDTO breedDTO) throws IOException {
        Breed breed = new Breed();
        BeanUtils.copyProperties(breedDTO, breed);
        // 将dto中的category转化为id
        Category category = categoryService
                .getOne(new LambdaQueryWrapper<Category>().eq(Category::getCode, breedDTO.getCategory()));
        if (category != null) {
            breed.setCategoryId(category.getId());
        }
        // 将dto中的size转化为id
        Category size = categoryService
                .getOne(new LambdaQueryWrapper<Category>().eq(Category::getCode, breedDTO.getSize()));
        if (size != null) {
            breed.setSizeId(size.getId());
        }
        // 将beginner转化为 0/1
        if (breedDTO.getBeginner() != null) {
            breed.setBeginner(breedDTO.getBeginner() ? 1 : 0);
        }
        // 将 List<String> careTip 转换为 JSON 字符串 ['xx','xxx']
        if (breedDTO.getCareTip() != null && !breedDTO.getCareTip().isEmpty()) {
            breed.setCareTip(objectMapper.writeValueAsString(breedDTO.getCareTip()));
        }
        boolean save = breedService.save(breed);
        ThrowUtils.throwIf(!save, ErrorCode.SYSTEM_ERROR);
        // categoryItem表存储品种对应的breedId
        CategoryItem petCategoryItem = new CategoryItem();
        petCategoryItem.setCategoryId(category.getId());
        petCategoryItem.setItemId(breed.getId());
        categoryItemService.save(petCategoryItem);
        // categoryItem表存储体型对应的breedId
        CategoryItem sizeCategoryItem = new CategoryItem();
        sizeCategoryItem.setCategoryId(size.getId());
        sizeCategoryItem.setItemId(breed.getId());
        categoryItemService.save(sizeCategoryItem);
        return ResultUtils.success(true);
    }

    // 查询所有品种接口
    @GetMapping("/page")
    public BaseResponse<Page<BreedVO>> getAllBreeds() throws IOException {
        List<Breed> breeds = breedService.list();
        List<BreedVO> breedVOS = breedService.getBreedVOS(breeds);
        Page<BreedVO> page = new Page<>(1, 10, breedVOS.size());
        page.setRecords(breedVOS);
        return ResultUtils.success(page);
    }

    @PutMapping
    public BaseResponse<Boolean> updateBreed(@RequestBody BreedDTO breedDTO) throws IOException {
        Breed breed = new Breed();
        BeanUtils.copyProperties(breedDTO, breed);
        // 将dto中的category转化为id
        Category category = categoryService
                .getOne(new LambdaQueryWrapper<Category>().eq(Category::getCode, breedDTO.getCategory()));
        if (category != null) {
            breed.setCategoryId(category.getId());
        }
        // 将dto中的size转化为id
        Category size = categoryService
                .getOne(new LambdaQueryWrapper<Category>().eq(Category::getCode, breedDTO.getSize()));
        if (size != null) {
            breed.setSizeId(size.getId());
        }
        // 将beginner转化为 0/1
        if (breedDTO.getBeginner() != null) {
            breed.setBeginner(breedDTO.getBeginner() ? 1 : 0);
        }
        // 将 List<String> careTip 转换为 JSON 字符串 ['xx','xxx']
        if (breedDTO.getCareTip() != null && !breedDTO.getCareTip().isEmpty()) {
            breed.setCareTip(objectMapper.writeValueAsString(breedDTO.getCareTip()));
        }
        boolean update = breedService.updateById(breed);
        ThrowUtils.throwIf(!update, ErrorCode.SYSTEM_ERROR);
        return ResultUtils.success(true);
    }

    @DeleteMapping("/{id}")
    public BaseResponse<Boolean> deleteBreed(@PathVariable Long id) {
        Breed breed = breedService.getById(id);
        ThrowUtils.throwIf(breed == null, ErrorCode.NOT_FOUND_ERROR);
        boolean delete = breedService.removeById(id);
        ThrowUtils.throwIf(!delete, ErrorCode.SYSTEM_ERROR);
        // 删除categoryItem表对应的breedId
        categoryItemService.remove(new LambdaQueryWrapper<CategoryItem>().eq(CategoryItem::getItemId, id));
        return ResultUtils.success(true);
    }

}
