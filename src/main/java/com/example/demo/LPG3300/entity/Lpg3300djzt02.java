package com.example.demo.LPG3300.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 
 * @TableName LPG3300DJZT02
 */
@TableName(value ="LPG3300DJZT02")
@Data
public class Lpg3300djzt02 implements Serializable {
    /**
     * P2制动器过热
     */
    private double ydjzt003;

    /**
     * P2制动器磨损
     */
    private double ydjzt006;

    /**
     * P2电机过载
     */
    private double ydjzt009;

    /**
     * P2电机断相
     */
    private double ydjzt010;

    /**
     * P2电机电流
     */
    private double ydjzt044;

    /**
     * P2电机转速
     */
    private double ydjzt045;

    /**
     * 舵机低液位
     */
    private double ydjzt004;

    /**
     * 舵机舵角显示
     */
    private double ydjzt067;

    /**
     * 时间戳
     */
    @TableId
    private String ts;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}