package com.pet.lovepet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pet.lovepet.model.entity.Like;
import com.pet.lovepet.service.LikeService;
import com.pet.lovepet.mapper.LikeMapper;
import org.springframework.stereotype.Service;

/**
* @author 29358
* @description 针对表【t_like(点赞记录表)】的数据库操作Service实现
* @createDate 2025-06-05 09:59:04
*/
@Service
public class LikeServiceImpl extends ServiceImpl<LikeMapper, Like>
    implements LikeService{

}




