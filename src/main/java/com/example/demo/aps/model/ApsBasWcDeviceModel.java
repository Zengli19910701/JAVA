package com.example.demo.aps.model;

import lombok.Data;


@Data
public class ApsBasWcDeviceModel {
    /**
     * 主键
     */
    private String id;

    //设备编号
    private String maCodice;

    //设备名称
    private String maDesmac;

    //工作中心编号
    private String clCodice;

    //工作中心名称
    private String clDescdl;


}