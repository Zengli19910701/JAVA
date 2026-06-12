package com.example.demo.outsource.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class OutsourceModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 存货ID
     */
    private String inventoryId;
    /**
     * 父ID
     */
    private String parentId;
    /**
     * 排序号
     */
    private String sequence;
    /**
     * 隐藏标识
     */
    private String hideFlag;
    /**
     * 备注
     */
    private String remark;
    /**
     * 数量（用量）
     */
    private String num;
    /**
     * 系列（标记同一个BOM的节点）
     */
    private String tecVersionId;
    //存货编号
    private String inventoryNo;
    //存货名称
    private String inventoryName;
    //存货规格
    private String specifications;
    //是否自制
    private String isSelfMade;
    //父节点存货编码
    private String parentInventoryNo;
    //父节点存货名称
    private String parentInventoryName;
    //父节点编码+名称
    private String parentName;

    private String orderNo;
    private String outsourceState;
    private String supplierName;
}
