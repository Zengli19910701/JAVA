package com.example.demo.station.model;

import lombok.Data;

@Data
public class WsCheckModInfoModel {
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
