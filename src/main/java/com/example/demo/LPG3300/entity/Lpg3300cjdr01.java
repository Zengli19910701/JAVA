package com.example.demo.LPG3300.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 
 * @TableName LPG3300CJDR01
 */
@TableName(value ="LPG3300CJDR01")
@Data
public class Lpg3300cjdr01 implements Serializable {
    /**
     * 高压端电压单向
     */
    private double cjdr001;

    /**
     * 应急电源电压单向
     */
    private double cjdr002;

    /**
     * 应急电源电流单向
     */
    private double cjdr003;

    /**
     * 高压端电压双向
     */
    private double cjdr004;

    /**
     * 超级电容电流双向
     */
    private double cjdr006;

    /**
     * 超级电容电压双向
     */
    private double cjdr005;

    /**
     * 时间戳
     */
    @TableId
    private String ts;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}