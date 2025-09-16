package com.pet.lovepet.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pet.lovepet.constant.APPConstants;
import com.pet.lovepet.exception.BusinessException;
import com.pet.lovepet.exception.ErrorCode;
import com.pet.lovepet.exception.ThrowUtils;
import com.pet.lovepet.mapper.UserMapper;
import com.pet.lovepet.model.entity.User;
import com.pet.lovepet.model.enums.UserRoleEnum;
import com.pet.lovepet.model.vo.LoginUserVO;
import com.pet.lovepet.model.vo.UserVO;
import com.pet.lovepet.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author 29358
* @description 针对表【t_user(用户信息表)】的数据库操作Service实现
* @createDate 2025-06-05 09:59:04
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{
    @Override
    public long userRegister(String userAccount, String userPassword, String checkPassword) {
        // 检验参数
        ThrowUtils.throwIf(StrUtil.hasBlank(userAccount, userPassword, checkPassword),
                ErrorCode.PARAMS_ERROR, "参数为空");
        ThrowUtils.throwIf(userAccount.length() < 4, ErrorCode.PARAMS_ERROR, "用户账号过短");
        ThrowUtils.throwIf(userPassword.length() < 6, ErrorCode.PARAMS_ERROR, "密码过短");
        ThrowUtils.throwIf(!userPassword.equals(checkPassword), ErrorCode.PARAMS_ERROR, "两次密码不一致");

        // 检查账号是否重复
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUserAccount, userAccount);
        Long count = this.baseMapper.selectCount(queryWrapper);
        ThrowUtils.throwIf(count > 0, ErrorCode.PARAMS_ERROR, "此账号已被注册");

        // 密码加密
        String encryptPassword = getEncryptPassword(userPassword);

        // 插入数据库
        User user = new User();
        user.setUserAccount(userAccount);
        user.setPassword(encryptPassword);
        user.setUserName("无名");
        user.setRole(UserRoleEnum.USER.getValue());
        boolean save = save(user);
        ThrowUtils.throwIf(!save, ErrorCode.SYSTEM_ERROR, "注册失败");
        return user.getId();
    }

    @Override
    public String getEncryptPassword(String password){
        return DigestUtils.md5DigestAsHex((APPConstants.PASSWORD_SALT + password).getBytes());
    }

    @Override
    public LoginUserVO userLogin(String userAccount, String userPassword, Boolean isAdmin, HttpServletRequest request) {
        // 检验参数
        ThrowUtils.throwIf(StrUtil.hasBlank(userAccount, userPassword), ErrorCode.PARAMS_ERROR, "参数为空");
        ThrowUtils.throwIf(userAccount.length() < 4, ErrorCode.PARAMS_ERROR, "用户账号错误");
        ThrowUtils.throwIf(userPassword.length() < 6, ErrorCode.PARAMS_ERROR, "密码错误");

        // 检查账号是否存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUserAccount, userAccount);
        if (isAdmin) {
            queryWrapper.eq(User::getRole, UserRoleEnum.ADMIN.getValue());
        } else {
            queryWrapper.eq(User::getRole, UserRoleEnum.USER.getValue());
        }
        User user = this.getOne(queryWrapper);
        ThrowUtils.throwIf(user == null, ErrorCode.PARAMS_ERROR, "账号不存在");

        // 查询用户密码是否正确
        String encryptPassword = getEncryptPassword(userPassword);
        ThrowUtils.throwIf(!user.getPassword().equals(encryptPassword), ErrorCode.PARAMS_ERROR, "密码错误");

        // 检查账号是否封禁
        ThrowUtils.throwIf("forbidden".equals(user.getStatus()), ErrorCode.PARAMS_ERROR, "账号已被封禁");

        // 保存用户登录态
        request.getSession().setAttribute(APPConstants.USER_LOGIN_STATUS, user);
        return this.getLoginUserVO(user);
    }

    @Override
    public User getLoginUser(HttpServletRequest request) {
        // 判断是否登录
        User currentUser = (User) request.getSession().getAttribute(APPConstants.USER_LOGIN_STATUS);
        if (currentUser == null || currentUser.getId() == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }

        // 从数据库中再次查询用户（因为缓存中的数据有可能被修改了）
        currentUser = this.getById(currentUser.getId());
        if (currentUser == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        return currentUser;
    }

    @Override
    public LoginUserVO getLoginUserVO(User user) {
        if (user == null) {
            return null;
        }
        LoginUserVO loginUserVO = new LoginUserVO();
        BeanUtils.copyProperties(user, loginUserVO);
        return loginUserVO;
    }

    @Override
    public UserVO getUserVO(User user) {
        if (user == null) {
            return null;
        }
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        return userVO;
    }

    @Override
    public List<UserVO> getUserVOList(List<User> userList) {
        if (userList == null || userList.isEmpty()) {
            return new ArrayList<>();
        }
        return userList.stream().map(this::getUserVO).collect(Collectors.toList());
    }


    @Override
    public boolean userLogout(HttpServletRequest request) {
        // 判断是否登录
        User currentUser = (User) request.getSession().getAttribute(APPConstants.USER_LOGIN_STATUS);
        if (currentUser == null || currentUser.getId() == null) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "未登录");
        }
        // 移除登录态
        request.getSession().removeAttribute(APPConstants.USER_LOGIN_STATUS);
        return true;
    }

    @Override
    public boolean isAdmin(User user) {
        return user != null && UserRoleEnum.ADMIN.getValue().equals(user.getRole());
    }
}




