package com.pet.lovepet.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pet.lovepet.common.BaseResponse;
import com.pet.lovepet.common.ResultUtils;
import com.pet.lovepet.model.entity.Carousel;
import com.pet.lovepet.service.CarouselService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/carousel")
public class CarouselController {

    @Resource
    private CarouselService carouselService;

    // 查询所有轮播图
    @GetMapping
    public BaseResponse<Page<Carousel>> getAllCarousels() {
        List<Carousel> carouselList = carouselService.list();
        Page<Carousel> page = new Page<>(1, 10, carouselList.size());
        page.setRecords(carouselList);
        return ResultUtils.success(page);
    }

    // 根据ID查询轮播图
    @GetMapping("/{id}")
    public BaseResponse<Carousel> getCarouselById(@PathVariable Long id) {
        return ResultUtils.success(carouselService.getById(id));
    }

    // 创建轮播图
    @PostMapping
    public BaseResponse<Boolean> createCarousel(@RequestBody Carousel carousel) {
        return ResultUtils.success(carouselService.save(carousel));
    }

    // 更新轮播图
    @PutMapping
    public BaseResponse<Boolean> updateCarousel(@RequestBody Carousel carousel) {
        return ResultUtils.success(carouselService.updateById(carousel));
    }

    // 删除轮播图
    @DeleteMapping("/{id}")
    public BaseResponse<Boolean> deleteCarousel(@PathVariable Long id) {
        return ResultUtils.success(carouselService.removeById(id));
    }

}
