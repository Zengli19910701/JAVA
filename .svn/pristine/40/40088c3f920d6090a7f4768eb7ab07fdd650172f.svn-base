package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

//工序检验表
@Data
@TableName("WS_PROCESSCHECK")
public class WsProCheck {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //工序ID 关联WS_ORDERJOBS
    private String laId;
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
    //检测值
    private double val;
    //来源 0:工艺指定/1:手动添加
    private String lx;
    //单件信息表ID 关联BAS_SINGLEINFO
    private String osId;

}
