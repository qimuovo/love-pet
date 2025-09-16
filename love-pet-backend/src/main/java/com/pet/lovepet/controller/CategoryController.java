package com.pet.lovepet.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pet.lovepet.common.BaseResponse;
import com.pet.lovepet.common.ResultUtils;
import com.pet.lovepet.constant.APPConstants;
import com.pet.lovepet.exception.ErrorCode;
import com.pet.lovepet.exception.ThrowUtils;
import com.pet.lovepet.model.entity.Category;
import com.pet.lovepet.model.entity.CategoryItem;
import com.pet.lovepet.service.CategoryItemService;
import com.pet.lovepet.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Resource
    private CategoryService categoryService;
    @Resource
    private CategoryItemService categoryItemService;

    // 查询帖子所有分类
    @GetMapping("/post")
    public BaseResponse<List<Category>> getPostCategories() {
        List<Category> categories = categoryService.list(
                new LambdaQueryWrapper<Category>().eq(Category::getType, APPConstants.ITEM_POST)
        );
        return ResultUtils.success(categories);
    }

    // 查询文章所有分类
    @GetMapping("/article")
    public BaseResponse<List<Category>> getArticleCategories() {
        List<Category> categories = categoryService.list(
                new LambdaQueryWrapper<Category>().eq(Category::getType, APPConstants.ITEM_ARTICLE)
        );
        return ResultUtils.success(categories);
    }

    // 查询体型所有分类
    @GetMapping("/size")
    public BaseResponse<List<Category>> getSizeCategories() {
        List<Category> categories = categoryService.list(
                new LambdaQueryWrapper<Category>().eq(Category::getType, APPConstants.ITEM_SIZE)
        );
        return ResultUtils.success(categories);
    }

    // 查询宠物所有分类
    @GetMapping("/pet")
    public BaseResponse<List<Category>> getPetCategories() {
        List<Category> categories = categoryService.list(
                new LambdaQueryWrapper<Category>().eq(Category::getType, APPConstants.ITEM_PET)
        );
        return ResultUtils.success(categories);
    }

    // 创建分类
    @PostMapping
    public BaseResponse<Boolean> createCategory(@RequestBody Category category) {
        boolean save = categoryService.save(category);
        ThrowUtils.throwIf(!save, ErrorCode.SYSTEM_ERROR);
        return ResultUtils.success(true);
    }

    // 更新分类
    @PutMapping
    public BaseResponse<Boolean> updateCategory(@RequestBody Category category) {
        return ResultUtils.success(categoryService.updateById(category));
    }

    // 删除分类（仅当该分类下没有帖子时）
    @DeleteMapping("/{id}")
    public BaseResponse<Boolean> deleteCategory(@PathVariable Long id) {
        long count = categoryItemService.count(
                new LambdaQueryWrapper<CategoryItem>().eq(CategoryItem::getCategoryId, id)
        );
        ThrowUtils.throwIf(count > 0, ErrorCode.OPERATION_ERROR, "该分类下有帖子，不能删除该分类");
        boolean result = categoryService.removeById(id);
        return ResultUtils.success(result);
    }

}
