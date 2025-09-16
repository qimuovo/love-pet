package com.pet.lovepet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pet.lovepet.model.dto.pet.PetQueryRequest;
import com.pet.lovepet.model.entity.Breed;
import com.pet.lovepet.model.entity.Category;
import com.pet.lovepet.model.entity.Pet;
import com.pet.lovepet.model.entity.User;
import com.pet.lovepet.model.vo.PetVO;
import com.pet.lovepet.model.vo.UserVO;
import com.pet.lovepet.service.BreedService;
import com.pet.lovepet.service.CategoryService;
import com.pet.lovepet.service.PetService;
import com.pet.lovepet.mapper.PetMapper;
import com.pet.lovepet.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author 29358
* @description 针对表【t_pet(宠物信息表)】的数据库操作Service实现
* @createDate 2025-06-05 20:01:12
*/
@Service
public class PetServiceImpl extends ServiceImpl<PetMapper, Pet>
    implements PetService{

    @Resource
    private UserService userService;

    @Resource
    private BreedService breedService;

    @Resource
    private CategoryService categoryService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Page<PetVO> listPetVOByPage(PetQueryRequest petQueryRequest) {
        long current = petQueryRequest.getCurrent();
        long size = petQueryRequest.getPageSize();
        
        // 构建查询条件
        QueryWrapper<Pet> queryWrapper = new QueryWrapper<>();
        
        // 根据宠物名字模糊查询
        if (StringUtils.isNotBlank(petQueryRequest.getName())) {
            queryWrapper.like("name", petQueryRequest.getName());
        }
        
        // 根据品种ID查询
        if (petQueryRequest.getBreedId() != null) {
            queryWrapper.eq("breed_id", petQueryRequest.getBreedId());
        }
        
        // 根据用户ID查询
        if (petQueryRequest.getUserId() != null) {
            queryWrapper.eq("user_id", petQueryRequest.getUserId());
        }
        
        // 根据状态查询
        if (StringUtils.isNotBlank(petQueryRequest.getStatus())) {
            queryWrapper.eq("status", petQueryRequest.getStatus());
        }
        
        // 根据性别查询
        if (petQueryRequest.getGender() != null) {
            queryWrapper.eq("gender", petQueryRequest.getGender());
        }
        
        // 根据搜索关键词查询（名字或描述）
        if (StringUtils.isNotBlank(petQueryRequest.getSearchText())) {
            queryWrapper.and(qw -> qw.like("name", petQueryRequest.getSearchText())
                    .or().like("description", petQueryRequest.getSearchText()));
        }
        
        // 按创建时间倒序
        queryWrapper.orderByDesc("create_time");
        
        Page<Pet> petPage = this.page(new Page<>(current, size), queryWrapper);
        
        // 转换为VO
        List<PetVO> petVOList = getPetVOList(petPage.getRecords());
        
        Page<PetVO> petVOPage = new Page<>(current, size, petPage.getTotal());
        petVOPage.setRecords(petVOList);
        
        return petVOPage;
    }

    @Override
    public PetVO getPetVO(Pet pet) {
        if (pet == null) {
            return null;
        }
        
        PetVO petVO = new PetVO();
        BeanUtils.copyProperties(pet, petVO);
        
        // 设置性别文本
        petVO.setGenderText(pet.getGender() != null && pet.getGender() == 1 ? "男" : "女");
        
        // 设置状态文本
        switch (pet.getStatus()) {
            case "approved":
                petVO.setStatusText("已审核");
                break;
            case "pending":
                petVO.setStatusText("待审核");
                break;
            case "rejected":
                petVO.setStatusText("已拒绝");
                break;
            default:
                petVO.setStatusText("未知");
        }
        
        // 解析照片JSON
        if (StringUtils.isNotBlank(pet.getPhotos())) {
            try {
                List<String> photos = objectMapper.readValue(pet.getPhotos(), new TypeReference<List<String>>() {});
                petVO.setPhotos(photos);
            } catch (Exception e) {
                // 解析失败时设置空列表
                petVO.setPhotos(List.of());
            }
        } else {
            petVO.setPhotos(List.of());
        }
        
        // 获取品种信息
        if (pet.getBreedId() != null) {
            Breed breed = breedService.getById(pet.getBreedId());
            if (breed != null) {
                petVO.setBreedName(breed.getName());
                // 获取品种分类
                if (breed.getCategoryId() != null) {
                    Category category = categoryService.getById(breed.getCategoryId());
                    if (category != null) {
                        petVO.setCategory(category.getCode());
                    }
                }
            }
        }
        
        // 获取用户信息
        User user = userService.getById(pet.getUserId());
        if (user != null) {
            UserVO userVO = new UserVO();
            BeanUtils.copyProperties(user, userVO);
            petVO.setUser(userVO);
        }
        
        return petVO;
    }

    @Override
    public List<PetVO> getPetVOList(List<Pet> petList) {
        if (petList == null || petList.isEmpty()) {
            return List.of();
        }
        
        // 批量获取用户信息
        Set<Long> userIdSet = petList.stream().map(Pet::getUserId).collect(Collectors.toSet());
        Map<Long, List<User>> userIdUserListMap = userService.listByIds(userIdSet).stream()
                .collect(Collectors.groupingBy(User::getId));
        
        // 批量获取品种信息
        Set<Long> breedIdSet = petList.stream().map(Pet::getBreedId).collect(Collectors.toSet());
        Map<Long, List<Breed>> breedIdBreedListMap = breedService.listByIds(breedIdSet).stream()
                .collect(Collectors.groupingBy(Breed::getId));
        
        return petList.stream().map(pet -> {
            PetVO petVO = new PetVO();
            BeanUtils.copyProperties(pet, petVO);
            
            // 设置性别文本
            petVO.setGenderText(pet.getGender() != null && pet.getGender() == 1 ? "男" : "女");
            
            // 设置状态文本
            switch (pet.getStatus()) {
                case "approved":
                    petVO.setStatusText("已审核");
                    break;
                case "pending":
                    petVO.setStatusText("待审核");
                    break;
                case "rejected":
                    petVO.setStatusText("已拒绝");
                    break;
                default:
                    petVO.setStatusText("未知");
            }
            
            // 解析照片JSON
            if (StringUtils.isNotBlank(pet.getPhotos())) {
                try {
                    List<String> photos = objectMapper.readValue(pet.getPhotos(), new TypeReference<List<String>>() {});
                    petVO.setPhotos(photos);
                } catch (Exception e) {
                    petVO.setPhotos(List.of());
                }
            } else {
                petVO.setPhotos(List.of());
            }
            
            // 设置品种信息
            if (pet.getBreedId() != null) {
                List<Breed> breedList = breedIdBreedListMap.get(pet.getBreedId());
                if (breedList != null && !breedList.isEmpty()) {
                    Breed breed = breedList.get(0);
                    petVO.setBreedName(breed.getName());
                    // 获取品种分类
                    if (breed.getCategoryId() != null) {
                        Category category = categoryService.getById(breed.getCategoryId());
                        if (category != null) {
                            petVO.setCategory(category.getCode());
                        }
                    }
                }
            }
            
            // 设置用户信息
            List<User> userList = userIdUserListMap.get(pet.getUserId());
            if (userList != null && !userList.isEmpty()) {
                User user = userList.get(0);
                UserVO userVO = new UserVO();
                BeanUtils.copyProperties(user, userVO);
                petVO.setUser(userVO);
            }
            
            return petVO;
        }).collect(Collectors.toList());
    }

    @Override
    public boolean reviewPet(Long petId, String status, String reviewMessage) {
        Pet pet = this.getById(petId);
        if (pet == null) {
            return false;
        }
        
        pet.setStatus(status);
        return this.updateById(pet);
    }

    @Override
    public void addViewCount(Long petId) {
        Pet pet = this.getById(petId);
        if (pet != null) {
            pet.setViews(pet.getViews() == null ? 1 : pet.getViews() + 1);
            this.updateById(pet);
        }
    }
}




