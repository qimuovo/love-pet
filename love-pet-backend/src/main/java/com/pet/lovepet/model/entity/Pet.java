package com.pet.lovepet.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
import lombok.Data;

/**
 * 宠物信息表
 * @TableName t_pet
 */
@TableName(value ="t_pet")
@Data
public class Pet {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 所属用户ID
     */
    private Long userId;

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
     * 宠物照片列表（JSON格式存储）
     */
    private String photos;

    /**
     * 状态（approved：已审核，pending：待审核，rejected：已拒绝）
     */
    private String status;

    /**
     * 浏览量
     */
    private Integer views;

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