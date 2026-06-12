package com.example.demo.dataAnalysis.model;

import lombok.Data;

@Data
public class ZDDataModel {

    //记录id
    private String id;

    //船舶Id
    private String shipid;

    //船舶名称
    private String shipname;

    //数据采集时间
    private  String ts;

    //原始记录
    private String recodes;

    //备注
    private String remark;
}
