package com.pet.lovepet.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
import lombok.Data;

/**
 * 图片资源表
 * @TableName t_picture
 */
@TableName(value ="t_picture")
@Data
public class Picture {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 所属类型（文章article、帖子post、宠物pet）
     */
    private String type;

    /**
     * 对应项ID
     */
    private Long itemId;

    /**
     * 图片URL
     */
    private String url;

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