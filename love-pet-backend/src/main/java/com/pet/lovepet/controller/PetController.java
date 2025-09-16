package com.pet.lovepet.controller;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pet.lovepet.annotation.AuthCheck;
import com.pet.lovepet.common.BaseResponse;
import com.pet.lovepet.common.DeleteRequest;
import com.pet.lovepet.common.ResultUtils;
import com.pet.lovepet.constant.APPConstants;
import com.pet.lovepet.exception.BusinessException;
import com.pet.lovepet.exception.ErrorCode;
import com.pet.lovepet.exception.ThrowUtils;
import com.pet.lovepet.model.dto.pet.*;
import com.pet.lovepet.model.entity.Pet;
import com.pet.lovepet.model.entity.User;
import com.pet.lovepet.model.vo.PetVO;
import com.pet.lovepet.service.PetService;
import com.pet.lovepet.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 宠物接口
 */
@RestController
@RequestMapping("/pet")
@Slf4j
public class PetController {

    @Resource
    private PetService petService;

    @Resource
    private UserService userService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 创建宠物（用户发布）
     */
    @PostMapping("/add")
    public BaseResponse<Long> addPet(@RequestBody PetAddRequest petAddRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(petAddRequest == null, ErrorCode.PARAMS_ERROR);

        // 参数校验
        String name = petAddRequest.getName();
        String description = petAddRequest.getDescription();
        List<String> photos = petAddRequest.getPhotos();

        ThrowUtils.throwIf(StringUtils.isBlank(name), ErrorCode.PARAMS_ERROR, "宠物名称不能为空");
        ThrowUtils.throwIf(StringUtils.isBlank(description), ErrorCode.PARAMS_ERROR, "宠物简介不能为空");
        ThrowUtils.throwIf(photos == null || photos.isEmpty(), ErrorCode.PARAMS_ERROR, "请至少上传一张照片");

        // 获取登录用户
        User loginUser = userService.getLoginUser(request);

        Pet pet = new Pet();
        BeanUtils.copyProperties(petAddRequest, pet);
        pet.setUserId(loginUser.getId());
        pet.setStatus("pending"); // 默认待审核状态
        pet.setViews(0);

        // 将照片列表转换为JSON字符串存储
        try {
            pet.setPhotos(objectMapper.writeValueAsString(photos));
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "照片数据处理失败");
        }

        // 设置头像为第一张照片
        if (!photos.isEmpty()) {
            pet.setAvatar(photos.get(0));
        }

        boolean result = petService.save(pet);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);

        return ResultUtils.success(pet.getId());
    }

    /**
     * 删除宠物
     */
    @PostMapping("/delete")
    public BaseResponse<Boolean> deletePet(@RequestBody DeleteRequest deleteRequest, HttpServletRequest request) {
        if (deleteRequest == null || deleteRequest.getId() <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        
        User user = userService.getLoginUser(request);
        long id = deleteRequest.getId();
        
        // 判断是否存在
        Pet oldPet = petService.getById(id);
        ThrowUtils.throwIf(oldPet == null, ErrorCode.NOT_FOUND_ERROR);
        
        // 仅本人或管理员可删除
        User loginUser = userService.getLoginUser(request);
        if (!oldPet.getUserId().equals(user.getId()) && !userService.isAdmin(loginUser)) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }
        
        boolean b = petService.removeById(id);
        return ResultUtils.success(b);
    }

    /**
     * 更新宠物（仅本人）
     */
    @PostMapping("/update")
    public BaseResponse<Boolean> updatePet(@RequestBody PetUpdateRequest petUpdateRequest, HttpServletRequest request) {
        if (petUpdateRequest == null || petUpdateRequest.getId() <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        
        User user = userService.getLoginUser(request);
        long id = petUpdateRequest.getId();
        
        // 判断是否存在
        Pet oldPet = petService.getById(id);
        ThrowUtils.throwIf(oldPet == null, ErrorCode.NOT_FOUND_ERROR);
        
        // 仅本人可编辑
        if (!oldPet.getUserId().equals(user.getId())) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }

        Pet pet = new Pet();
        BeanUtils.copyProperties(petUpdateRequest, pet);
        
        // 参数校验
        String name = pet.getName();
        String description = pet.getDescription();
        List<String> photos = petUpdateRequest.getPhotos();

        if (StringUtils.isNotBlank(name)) {
            ThrowUtils.throwIf(name.length() > 50, ErrorCode.PARAMS_ERROR, "宠物名称过长");
        }
        if (StringUtils.isNotBlank(description)) {
            ThrowUtils.throwIf(description.length() > 500, ErrorCode.PARAMS_ERROR, "宠物简介过长");
        }

        // 处理照片列表
        if (photos != null && !photos.isEmpty()) {
            try {
                pet.setPhotos(objectMapper.writeValueAsString(photos));
                // 更新头像为第一张照片
                pet.setAvatar(photos.get(0));
            } catch (Exception e) {
                throw new BusinessException(ErrorCode.SYSTEM_ERROR, "照片数据处理失败");
            }
        }

        // 更新后需要重新审核
        pet.setStatus("pending");
        
        boolean result = petService.updateById(pet);
        return ResultUtils.success(result);
    }

    /**
     * 根据 id 获取宠物（封装类）
     */
    @GetMapping("/get/vo")
    public BaseResponse<PetVO> getPetVOById(long id, HttpServletRequest request) {
        ThrowUtils.throwIf(id <= 0, ErrorCode.PARAMS_ERROR);
        
        Pet pet = petService.getById(id);
        ThrowUtils.throwIf(pet == null, ErrorCode.NOT_FOUND_ERROR);
        
        // 增加浏览量
        petService.addViewCount(id);
        
        return ResultUtils.success(petService.getPetVO(pet));
    }

    /**
     * 分页获取宠物列表（仅展示已审核的）
     */
    @PostMapping("/list/page/vo")
    public BaseResponse<Page<PetVO>> listPetVOByPage(@RequestBody PetQueryRequest petQueryRequest) {
        long current = petQueryRequest.getCurrent();
        long size = petQueryRequest.getPageSize();
        
        // 限制爬虫
        ThrowUtils.throwIf(size > 20, ErrorCode.PARAMS_ERROR);
        
        // 只展示已审核的宠物
        petQueryRequest.setStatus("approved");
        
        Page<PetVO> petVOPage = petService.listPetVOByPage(petQueryRequest);
        return ResultUtils.success(petVOPage);
    }

    /**
     * 分页获取当前用户创建的宠物列表
     */
    @PostMapping("/my/list/page/vo")
    public BaseResponse<Page<PetVO>> listMyPetVOByPage(@RequestBody PetQueryRequest petQueryRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(petQueryRequest == null, ErrorCode.PARAMS_ERROR);
        
        User loginUser = userService.getLoginUser(request);
        petQueryRequest.setUserId(loginUser.getId());
        
        long current = petQueryRequest.getCurrent();
        long size = petQueryRequest.getPageSize();
        
        // 限制爬虫
        ThrowUtils.throwIf(size > 20, ErrorCode.PARAMS_ERROR);
        
        Page<PetVO> petVOPage = petService.listPetVOByPage(petQueryRequest);
        return ResultUtils.success(petVOPage);
    }

    // region 管理员接口

    /**
     * 分页获取宠物列表（管理员）
     */
    @PostMapping("/list/page/vo/admin")
    @AuthCheck(mustRole = APPConstants.ADMIN_ROLE)
    public BaseResponse<Page<PetVO>> listPetVOByPageAdmin(@RequestBody PetQueryRequest petQueryRequest) {
        long current = petQueryRequest.getCurrent();
        long size = petQueryRequest.getPageSize();
        
        Page<PetVO> petVOPage = petService.listPetVOByPage(petQueryRequest);
        return ResultUtils.success(petVOPage);
    }

    /**
     * 审核宠物
     */
    @PostMapping("/review")
    @AuthCheck(mustRole = APPConstants.ADMIN_ROLE)
    public BaseResponse<Boolean> reviewPet(@RequestBody PetReviewRequest petReviewRequest) {
        ThrowUtils.throwIf(petReviewRequest == null, ErrorCode.PARAMS_ERROR);
        
        Long id = petReviewRequest.getId();
        String status = petReviewRequest.getStatus();
        
        ThrowUtils.throwIf(id == null || id <= 0, ErrorCode.PARAMS_ERROR);
        ThrowUtils.throwIf(StringUtils.isBlank(status), ErrorCode.PARAMS_ERROR);
        ThrowUtils.throwIf(!status.equals("approved") && !status.equals("rejected"), ErrorCode.PARAMS_ERROR, "审核状态不正确");
        
        Pet pet = petService.getById(id);
        ThrowUtils.throwIf(pet == null, ErrorCode.NOT_FOUND_ERROR);
        
        boolean result = petService.reviewPet(id, status, petReviewRequest.getReviewMessage());
        return ResultUtils.success(result);
    }

    /**
     * 管理员删除宠物
     */
    @PostMapping("/delete/admin")
    @AuthCheck(mustRole = APPConstants.ADMIN_ROLE)
    public BaseResponse<Boolean> deletePetAdmin(@RequestBody DeleteRequest deleteRequest) {
        if (deleteRequest == null || deleteRequest.getId() <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        
        long id = deleteRequest.getId();
        
        // 判断是否存在
        Pet oldPet = petService.getById(id);
        ThrowUtils.throwIf(oldPet == null, ErrorCode.NOT_FOUND_ERROR);
        
        boolean b = petService.removeById(id);
        return ResultUtils.success(b);
    }

    // endregion
}