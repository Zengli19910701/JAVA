package com.example.demo.cargoDataAnalysis.model;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class RDNH426APPEALModel {
    /**
     * 报警记录ID
     */
    @TableId
    private String alarmid;

    /**
     * 报警信息
     */
    private String alarminfo;

    /**
     * 报警类型
     */
    private String alarmtype;

    /**
     * 责任人
     */
    private String alarmzrr;

    /**
     * 报警等级
     */
    private String alarmlev;

    /**
     * 报警时间
     */
    private Long startedts;

    /**
     * 是否同意申诉
     */
    private Long isagree;
}
