package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.csicit.ace.common.pojo.domain.OrgDepartmentDO;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.example.demo.basic.entity.BasInventory;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
@TableName("WIP_PURCHASE")
public class WipPurchase {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.ID_WORKER_STR)
    private String id;

    private String userId;
    @TableField(exist = false)
    private SysUserDO user;
    @TableField(exist = false)
    private OrgDepartmentDO dep;

    private String inventoryId;
    @TableField(exist = false)
    private BasInventory inventory;

    private Float qty;

    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date applyTime;

    private String remark;

    private String flowCode;

    private String nodeName;
}
