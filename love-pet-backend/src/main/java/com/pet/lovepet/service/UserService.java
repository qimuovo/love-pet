package com.pet.lovepet.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.pet.lovepet.model.entity.User;
import com.pet.lovepet.model.vo.LoginUserVO;
import com.pet.lovepet.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* @author 29358
* @description 针对表【t_user(用户信息表)】的数据库操作Service
* @createDate 2025-06-05 09:59:04
*/
public interface UserService extends IService<User> {
    /**
     * 用户注册
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 密码加密
     */
    String getEncryptPassword(String password);

    /**
     * 用户登录
     */
    LoginUserVO userLogin(String userAccount, String userPassword, Boolean isAdmin, HttpServletRequest request);

    /**
     * 获取当前登录用户信息
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * User转LoginUserVO
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * User转UserVO
     */
    UserVO getUserVO(User user);

    /**
     * UserList转UserVOList
     */
    List<UserVO> getUserVOList(List<User> userList);

    /**
     * 用户注销(退出登录）
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 判断是否是管理员
     */
    boolean isAdmin(User user);
}
