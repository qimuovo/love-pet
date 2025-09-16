package com.pet.lovepet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pet.lovepet.model.entity.Post;
import com.pet.lovepet.service.PostService;
import com.pet.lovepet.mapper.PostMapper;
import org.springframework.stereotype.Service;

/**
* @author 29358
* @description 针对表【t_post(用户交流帖子表)】的数据库操作Service实现
* @createDate 2025-06-05 09:59:04
*/
@Service
public class PostServiceImpl extends ServiceImpl<PostMapper, Post>
    implements PostService{

}




