package com.pet.lovepet.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * 修改用户请求
 */
@Data
public class UserUpdateRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 用户账号
     */
    private String userAccount;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 手机号码
     */
    private String phone;

    /**
     * 头像URL
     */
    private String avatar;

    /**
     * 密码
     */
    private String password;

    /**
     * 账号状态(active/forbidden)
     */
    private String status;

    /**
     * 角色（user/admin）
     */
    private String role;

    private static final long serialVersionUID = 1L;
}
