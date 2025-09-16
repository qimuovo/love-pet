package com.pet.lovepet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pet.lovepet.model.entity.Comment;
import com.pet.lovepet.service.CommentService;
import com.pet.lovepet.mapper.CommentMapper;
import org.springframework.stereotype.Service;

/**
* @author 29358
* @description 针对表【t_comment(帖子评论表)】的数据库操作Service实现
* @createDate 2025-06-05 09:59:04
*/
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment>
    implements CommentService{

}




