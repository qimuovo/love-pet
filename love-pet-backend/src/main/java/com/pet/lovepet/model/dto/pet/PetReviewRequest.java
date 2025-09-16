package com.pet.lovepet.model.dto.pet;

import lombok.Data;

import java.io.Serializable;

/**
 * 宠物审核请求
 */
@Data
public class PetReviewRequest implements Serializable {

    /**
     * 宠物ID
     */
    private Long id;

    /**
     * 审核状态（approved：通过，rejected：拒绝）
     */
    private String status;

    /**
     * 审核意见
     */
    private String reviewMessage;

    private static final long serialVersionUID = 1L;
}