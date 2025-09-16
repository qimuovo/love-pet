package com.pet.lovepet.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pet.lovepet.model.dto.pet.PetQueryRequest;
import com.pet.lovepet.model.entity.Pet;
import com.baomidou.mybatisplus.extension.service.IService;
import com.pet.lovepet.model.vo.PetVO;

import java.util.List;

/**
* @author 29358
* @description 针对表【t_pet(宠物信息表)】的数据库操作Service
* @createDate 2025-06-05 20:01:12
*/
public interface PetService extends IService<Pet> {

    /**
     * 分页查询宠物
     * @param petQueryRequest 查询请求
     * @return 分页结果
     */
    Page<PetVO> listPetVOByPage(PetQueryRequest petQueryRequest);

    /**
     * 获取宠物VO
     * @param pet 宠物实体
     * @return 宠物VO
     */
    PetVO getPetVO(Pet pet);

    /**
     * 获取宠物VO列表
     * @param petList 宠物实体列表
     * @return 宠物VO列表
     */
    List<PetVO> getPetVOList(List<Pet> petList);

    /**
     * 审核宠物
     * @param petId 宠物ID
     * @param status 审核状态
     * @param reviewMessage 审核意见
     * @return 是否成功
     */
    boolean reviewPet(Long petId, String status, String reviewMessage);

    /**
     * 增加浏览量
     * @param petId 宠物ID
     */
    void addViewCount(Long petId);
}
