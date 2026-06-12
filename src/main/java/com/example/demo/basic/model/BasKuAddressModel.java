package com.example.demo.basic.model;

import lombok.Data;

@Data
public class BasKuAddressModel {
    private String id;

    //库位编号
    private String kwnum;
    //库位名称
    private String kwname;
    //所在部门编码
    private String deptnum;
    //所在部门名称
    private String deptname;
    //备注
    private String remarks;
}
