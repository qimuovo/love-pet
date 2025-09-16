package com.pet.lovepet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pet.lovepet.model.entity.CategoryItem;
import com.pet.lovepet.service.CategoryItemService;
import com.pet.lovepet.mapper.CategoryItemMapper;
import org.springframework.stereotype.Service;

/**
* @author 29358
* @description 针对表【t_category_item(分类与具体内容项的关联关系表)】的数据库操作Service实现
* @createDate 2025-06-05 18:34:05
*/
@Service
public class CategoryItemServiceImpl extends ServiceImpl<CategoryItemMapper, CategoryItem>
    implements CategoryItemService{

}




