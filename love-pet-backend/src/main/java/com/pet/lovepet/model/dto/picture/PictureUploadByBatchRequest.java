package com.pet.lovepet.model.dto.picture;

import lombok.Data;

import java.io.Serializable;

@Data
public class PictureUploadByBatchRequest implements Serializable {
  
    /**  
     * 搜索词
     */  
    private String searchText;

    /**
     * 获取数量
     */
    private Integer count;

    /**
     * 名称前缀
     */
    private String namePrefix;

    private static final long serialVersionUID = 1L;
}
