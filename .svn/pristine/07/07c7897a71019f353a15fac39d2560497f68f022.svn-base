package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

//工序检验模板详细信息表
@Data
@TableName("WS_CHECKMODELINFO")
public class WsCheckModInfo {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //父表ID 关联WS_CHECKMODEL
    private String cmid;
    //检验类型
    private int ty;
    //检验顺序
    private int seq;
    //检验要求
    private String requires;
    //标准值
    private double standards;
    //最大值
    private double maxval;
    //最小值
    private double minval;
}
