package com.pet.lovepet.service;

import com.pet.lovepet.model.entity.Breed;
import com.baomidou.mybatisplus.extension.service.IService;
import com.pet.lovepet.model.vo.BreedVO;

import java.util.List;

/**
* @author 29358
* @description 针对表【t_breed(宠物品种百科表)】的数据库操作Service
* @createDate 2025-06-05 20:01:12
*/
public interface BreedService extends IService<Breed> {

    /**
     * entity转vo
     * @param breeds
     * @return
     */
    List<BreedVO> getBreedVOS(List<Breed> breeds);
}
