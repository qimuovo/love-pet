package com.pet.lovepet.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 点赞记录表
 * @TableName t_like
 */
@TableName(value ="t_like")
@Data
public class Like {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 点赞类型（pet、post）
     */
    private String type;

    /**
     * 被点赞的对象ID
     */
    private Long itemId;

    /**
     * 点赞用户ID
     */
    private Long userId;
}