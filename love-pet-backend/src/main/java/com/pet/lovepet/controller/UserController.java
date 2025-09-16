package com.pet.lovepet.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pet.lovepet.annotation.AuthCheck;
import com.pet.lovepet.common.BaseResponse;
import com.pet.lovepet.common.DeleteRequest;
import com.pet.lovepet.common.PageRequest;
import com.pet.lovepet.common.ResultUtils;
import com.pet.lovepet.constant.APPConstants;
import com.pet.lovepet.exception.BusinessException;
import com.pet.lovepet.exception.ErrorCode;
import com.pet.lovepet.exception.ThrowUtils;
import com.pet.lovepet.model.entity.User;
import com.pet.lovepet.model.vo.LoginUserVO;
import com.pet.lovepet.model.vo.UserVO;
import com.pet.lovepet.service.UserService;
import com.pet.lovepet.model.dto.user.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/register")
    @ApiOperation("用户注册")
    public BaseResponse<Long> register(@RequestBody UserRegisterRequest userRegisterRequest) {
        if (userRegisterRequest == null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        long userId = userService.userRegister(userRegisterRequest.getUserAccount(),
                userRegisterRequest.getPassword(), userRegisterRequest.getCheckPassword());
        return ResultUtils.success(userId);
    }

    @PostMapping("/login")
    @ApiOperation("用户登录")
    public BaseResponse<LoginUserVO> login(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {
        if (userLoginRequest == null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        LoginUserVO loginUserVO = userService.userLogin(userLoginRequest.getUserAccount(),
                userLoginRequest.getPassword(), userLoginRequest.getIsAdmin(), request);
        return ResultUtils.success(loginUserVO);
    }

    @GetMapping("/get/login")
    @ApiOperation("获取当前登录用户")
    public BaseResponse<LoginUserVO> getLoginUser(HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        return ResultUtils.success(userService.getLoginUserVO(loginUser));
    }

    @PostMapping("/logout")
    @ApiOperation("用户注销")
    public BaseResponse<Boolean> logout(HttpServletRequest request) {
        boolean isSuccess = userService.userLogout(request);
        return ResultUtils.success(isSuccess);
    }

    @GetMapping("/get")
    @ApiOperation("根据 id 获取用户（仅管理员）")
    public BaseResponse<User> getUserById(long id) {
        ThrowUtils.throwIf(id <= 0, ErrorCode.PARAMS_ERROR);
        User user = userService.getById(id);
        ThrowUtils.throwIf(user == null, ErrorCode.NOT_FOUND_ERROR);
        return ResultUtils.success(user);
    }

    @GetMapping("/get/vo")
    @ApiOperation("根据 id 获取包装类")
    public BaseResponse<UserVO> getUserVOById(long id) {
        BaseResponse<User> response = getUserById(id);
        User user = response.getData();
        return ResultUtils.success(userService.getUserVO(user));
    }

    @DeleteMapping
    @ApiOperation("删除用户")
    public BaseResponse<Boolean> deleteUser(@RequestBody DeleteRequest deleteRequest) {
        if (deleteRequest == null || deleteRequest.getId() <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        boolean b = userService.removeById(deleteRequest.getId());
        return ResultUtils.success(b);
    }

    @PutMapping
    @ApiOperation("更新用户")
    public BaseResponse<Boolean> updateUser(@RequestBody UserUpdateRequest userUpdateRequest) {
        if (userUpdateRequest == null || userUpdateRequest.getId() == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User user = new User();
        BeanUtils.copyProperties(userUpdateRequest, user);
        boolean result = userService.updateById(user);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(true);
    }

    @GetMapping("/list/page")
    @ApiOperation("分页获取用户封装列表（仅管理员）")
    public BaseResponse<Page<UserVO>> listUserVOByPage(PageRequest pageRequest) {
        long current = pageRequest.getCurrent();
        long pageSize = pageRequest.getPageSize();
        Page<User> page = userService.page(new Page<>(current, pageSize));
        // 将用户信息脱敏之后返回
        List<UserVO> userVOList = userService.getUserVOList(page.getRecords());
        Page<UserVO> userVOPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        userVOPage.setRecords(userVOList);
        return ResultUtils.success(userVOPage);
    }

}
