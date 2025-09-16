package com.pet.lovepet.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
import lombok.Data;

/**
 * 用户交流帖子表
 * @TableName t_post
 */
@TableName(value ="t_post")
@Data
public class Post {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 发帖用户ID
     */
    private Long userId;

    /**
     * 帖子分类ID
     */
    private Long categoryId;

    /**
     * 状态（approved：已审核，pending：待审核，rejected：已拒绝）
     */
    private String status;

    /**
     * 浏览量
     */
    private Integer views;

    /**
     * 帖子内容
     */
    private String content;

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