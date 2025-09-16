package com.pet.lovepet.model.dto.pet;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 宠物更新请求
 */
@Data
public class PetUpdateRequest implements Serializable {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 宠物名字
     */
    private String name;

    /**
     * 宠物品种ID
     */
    private Long breedId;

    /**
     * 年龄（单位：年）
     */
    private Integer age;

    /**
     * 性别（0：女，1：男）
     */
    private Integer gender;

    /**
     * 宠物头像URL
     */
    private String avatar;

    /**
     * 宠物简介
     */
    private String description;

    /**
     * 宠物照片列表
     */
    private List<String> photos;

    private static final long serialVersionUID = 1L;
}