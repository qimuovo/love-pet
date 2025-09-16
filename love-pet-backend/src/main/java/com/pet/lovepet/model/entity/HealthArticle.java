package com.pet.lovepet.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
import lombok.Data;

/**
 * 健康护理文章表
 * @TableName t_health_article
 */
@TableName(value ="t_health_article")
@Data
public class HealthArticle {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 分类ID
     */
    private Long categoryId;

    /**
     * 内容摘要
     */
    private String summary;

    /**
     * 封面图片URL
     */
    private String avatar;

    /**
     * 浏览量
     */
    private Integer views;

    /**
     * 预计阅读时间（如：5分钟）
     */
    private String readTime;

    /**
     * 文章内容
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