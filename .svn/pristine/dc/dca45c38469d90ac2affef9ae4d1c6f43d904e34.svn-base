package com.example.demo.check.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class InspectionRecordModel
{

    /**
     * 任务表ID
     */
    private String laId;

    /**
     * 生产批号
     */
    private String olCodice;

    /**
     * 工序号
     */
    private String laCodseq;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工号编码
     */
    private String projectno;

    /**
     * 工号名称
     */
    private String projectname;

    /**
     * 零件名称
     */
    private String ardesart;

    /**
     * 零件图号
     */
    private String arcodice;

    /**
     * 零件编码
     */
    private String arudm;

    /**
     * 计划数量
     */
    private Integer laQntprv;

    /**
     * 合格数量
     */
    private Integer goodQty;

    /**
     * 不合格数量
     */
    private Integer unlessQty;

    /**
     * 报废数量
     */
    private Integer badQty;

    /**
     * 检验时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date checkdate;

    /**
     * 检验人
     */
    private String checker;

    /**
     * 设备名称
     */
    private String deviceName;


}
