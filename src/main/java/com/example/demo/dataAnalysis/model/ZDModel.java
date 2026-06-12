package com.example.demo.dataAnalysis.model;

import lombok.Data;

@Data
public class ZDModel {
    /**
     * 主键
     */
    private String id;

    /**
     * 船舶Id
     */
    private String shipid;

    /**
     * 点位编码
     */
    private String point;

    /**
     * 点位名称
     */
    private String pname;

    /**
     * 云平台点位编码
     */
    private String cloudp;


}
