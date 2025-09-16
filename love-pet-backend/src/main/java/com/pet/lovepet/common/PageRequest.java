package com.pet.lovepet.common;

import lombok.Data;

/**
 * 通用分页请求类
 */
@Data
public class PageRequest {

    /**
     * 当前页号
     */
    private int current = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;
}
