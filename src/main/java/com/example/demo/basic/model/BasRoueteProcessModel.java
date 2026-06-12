package com.example.demo.basic.model;

import lombok.Data;

@Data
public class BasRoueteProcessModel
{
    /**
     * 主键
     */
    private String id;

    /**
     * 序号
     */
    private String xh;

    /**
     * 工序ID
     */
    private String gxId;

    /**
     * 工序编码
     */
    private String gxNum;

    /**
     * 工序名称
     */
    private String gxName;

    /**
     * 是否最后一道工序
     */
    private Integer isend;
    /**
     * 是否有备料
     */
    private Integer isbl;
    /**
     * 是否专检
     */
    private String inspectionFlag;
}
