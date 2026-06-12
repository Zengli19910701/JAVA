package com.example.demo.device.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class DeviceCategoryModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
//    private String id;
    /**
     * 分类编号
     */
    private String mtCodice;
    /**
     * 分类名称
     */
    private String mtName;
    /**
     * 父级编号
     */
    private String parentMtCodice;
    /**
     * 类别
     */
    private String tfmCodice;
    /**
     * 层级
     */
    private Integer Level;
    /**
     * 隐藏标识
     */
    private Integer lingyongFlag;
    /**
     * 备注
     */
    private String remarks;

}

