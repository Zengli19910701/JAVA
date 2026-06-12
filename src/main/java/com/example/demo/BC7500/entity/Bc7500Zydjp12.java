package com.example.demo.BC7500.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@TableName(value ="BC7500_ZYDJP12")
@Data
public class Bc7500Zydjp12 implements Serializable {
    /**
     * P2泵滤器堵塞
     */
    private int zydj016;

    /**
     * P2油箱低液位
     */
    private int zydj017;

    /**
     * P2泵电机断相
     */
    private int zydj021;

    /**
     * P2泵电机过载
     */
    private int zydj020;

    /**
     * P2泵变频器综合故障
     */
    private int zydj022;

    /**
     * P2泵控制电源故障
     */
    private int zydj019;

    /**
     * P2泵主电源故障
     */
    private int zydj018;

    /**
     * P2泵运行
     */
    private int zydj026;

    /**
     * P2泵A口工作压力
     */
    private double zydj059;

    /**
     * P2泵B口工作压力
     */
    private double zydj060;

    /**
     * P2油箱油温
     */
    private double zydj051;

    /**
     * P2泵电机电流
     */
    private double zydj055;

    /**
     * P2泵电机U绕组温度
     */
    private double zydj052;

    /**
     * P2泵电机V绕组温度
     */
    private double zydj053;

    /**
     * P2泵电机W绕组温度
     */
    private double zydj054;

    /**
     * 时间戳
     */
    @TableId
    private String ts;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}