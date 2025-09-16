package com.pet.lovepet.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 分类与具体内容项的关联关系表
 * @TableName t_category_item
 */
@TableName(value ="t_category_item")
@Data
public class CategoryItem {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 分类ID，关联t_category表
     */
    private Long categoryId;

    /**
     * 项目ID（如帖子ID、文章ID等）
     */
    private Long itemId;
}