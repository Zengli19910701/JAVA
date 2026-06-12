package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("BAS_ROUTE_DETAIL")
public class BasRouteDetail {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 工艺路线ID
     */
    private String brid;
    /**
     * 工序名称
     */
    private String processname;
    /**
     * 序号（排序号）
     */
    private Integer sequence;
    /**
     * remarks
     */
    private String remark;
    /**
     * 定额工时
     */
    private double degs;
    /**
     * 检验标识
     */
    private String checkflag;
}

