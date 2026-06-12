package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("BAS_INVENTORY")
public class BasInventory {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 存货编码
     */
    private String code;
    /**
     * 存货名称
     */
    private String inventoryName;
    /**
     * 种类ID
     */
    private String categoryId;
    /**
     * 自制/材料/外包
     */
    private Integer isSelfMade;
    /**
     * 单位
     */
    private String unit;
    /**
     * 单位
     */
    private String mainUnit;
    /**
     * 单位
     */
    private String auxUnit;
    /**
     * 规格型号
     */
    private String type;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;
    /**
     * 创建人ID
     */
    private String createUserId;
    /**
     * 创建人
     */
    private String createUserName;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 是否自制件
     */
    private Integer attributeFlag;
    /**
     * 供应商名称
     */
    private String supplierName;
}
