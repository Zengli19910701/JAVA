package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@TableName(value ="RDNH426APPEAL")
@Data
public class RDNH426APPEAL implements Serializable {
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

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}