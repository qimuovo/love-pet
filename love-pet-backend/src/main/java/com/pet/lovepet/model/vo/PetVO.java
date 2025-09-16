package com.pet.lovepet.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 宠物视图对象
 */
@Data
public class PetVO implements Serializable {

    /**
     * 主键ID
     */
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
     * 品种名称
     */
    private String breedName;

    /**
     * 品种分类（cat/dog等）
     */
    private String category;

    /**
     * 年龄（单位：年）
     */
    private Integer age;

    /**
     * 性别（0：女，1：男）
     */
    private Integer gender;

    /**
     * 性别文本
     */
    private String genderText;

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

    /**
     * 状态（approved：已审核，pending：待审核，rejected：已拒绝）
     */
    private String status;

    /**
     * 状态文本
     */
    private String statusText;

    /**
     * 浏览量
     */
    private Integer views;

    /**
     * 用户信息
     */
    private UserVO user;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}