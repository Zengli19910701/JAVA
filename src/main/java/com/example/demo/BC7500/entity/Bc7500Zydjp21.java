package com.example.demo.BC7500.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@TableName(value ="BC7500_ZYDJP21")
@Data
public class Bc7500Zydjp21 implements Serializable {
    /**
     * 舵角控制失效
     */
    private int zydj027;

    /**
     * 舵机操舵指令
     */
    private double zydj068;

    /**
     * 舵机舵角显示
     */
    private double zydj066;

    /**
     * 舵机转舵速度
     */
    private double zydj067;

    /**
     * P1泵滤器堵塞
     */
    private int zydj005;

    /**
     * P1油箱低液位
     */
    private int zydj006;

    /**
     * P1泵电机断相
     */
    private int zydj010;

    /**
     * P1泵电机过载
     */
    private int zydj009;

    /**
     * P1泵变频器综合故障
     */
    private int zydj011;

    /**
     * P1泵控制电源故障
     */
    private int zydj008;

    /**
     * P1泵主电源故障
     */
    private int zydj007;

    /**
     * P1泵运行
     */
    private int zydj015;

    /**
     * P1泵A口工作压力
     */
    private double zydj047;

    /**
     * P1泵B口工作压力
     */
    private double zydj048;

    /**
     * P1油箱油温
     */
    private double zydj039;

    /**
     * P1泵电机电流
     */
    private double zydj043;

    /**
     * P1泵电机U绕组温度
     */
    private double zydj040;

    /**
     * P1泵电机V绕组温度
     */
    private double zydj041;

    /**
     * P1泵电机W绕组温度
     */
    private double zydj042;

    /**
     * 时间戳
     */
    @TableId
    private String ts;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}