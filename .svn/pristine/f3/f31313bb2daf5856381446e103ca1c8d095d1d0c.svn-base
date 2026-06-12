package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("BAS_ROUTE")
public class BasRoute {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 路线名称
     */
    private String routeName;
    /**
     * 路线类别
     */
    private String categoryId;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;
    /**
     * 备注
     */
    private String remark;
    /**
     * 生产订单ID
     */
    private String smid;
}

