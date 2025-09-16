package com.pet.lovepet.model.dto.pet;

import com.pet.lovepet.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 宠物查询请求
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PetQueryRequest extends PageRequest implements Serializable {

    /**
     * 宠物名字
     */
    private String name;

    /**
     * 宠物品种ID
     */
    private Long breedId;

    /**
     * 所属用户ID
     */
    private Long userId;

    /**
     * 状态（approved：已审核，pending：待审核，rejected：已拒绝）
     */
    private String status;

    /**
     * 性别（0：女，1：男）
     */
    private Integer gender;

    /**
     * 搜索关键词
     */
    private String searchText;

    private static final long serialVersionUID = 1L;
}