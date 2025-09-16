package com.pet.lovepet.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
import lombok.Data;

/**
 * 宠物品种百科表
 * @TableName t_breed
 */
@TableName(value ="t_breed")
@Data
public class Breed {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 品种名称
     */
    private String name;

    /**
     * 所属分类ID（如猫、狗）
     */
    private Long categoryId;

    /**
     * 体型分类ID（如大型、中型、小型）
     */
    private Long sizeId;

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
    private Integer beginner;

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
    private String careTip;

    /**
     * 健康说明
     */
    private String healthNote;

    /**
     * 是否删除
     */
    @TableLogic
    private Integer isDeleted;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}