package com.pet.lovepet.model.dto;

import lombok.Data;

import java.util.List;

@Data
public class BreedDTO {
    /**
     * id
     */
    private Long id;

    /**
     * 品种名称
     */
    private String name;

    /**
     * 所属分类
     */
    private String category;

    /**
     * 体型分类
     */
    private String size;

    /**
     * 性格特征
     */
    private String temperament;

    /**
     * 护理难度
     */
    private String careLevel;

    /**
     * 平均寿命
     */
    private String lifespan;

    /**
     * 是否适合新手（0否 1是）
     */
    private Boolean beginner;

    /**
     * 品种图片URL
     */
    private String avatar;

    /**
     * 品种简介
     */
    private String description;

    /**
     * 主要特征
     */
    private String characteristics;

    /**
     * 护理建议
     */
    private List<String> careTip;

    /**
     * 健康说明
     */
    private String healthNote;
}
