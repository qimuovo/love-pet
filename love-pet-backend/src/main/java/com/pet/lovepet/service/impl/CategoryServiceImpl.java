package com.pet.lovepet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pet.lovepet.model.entity.Category;
import com.pet.lovepet.service.CategoryService;
import com.pet.lovepet.mapper.CategoryMapper;
import org.springframework.stereotype.Service;

/**
* @author 29358
* @description 针对表【t_category(通用分类表)】的数据库操作Service实现
* @createDate 2025-06-05 09:59:04
*/
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
    implements CategoryService{

}




