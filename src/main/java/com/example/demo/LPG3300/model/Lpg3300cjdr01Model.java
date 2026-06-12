package com.example.demo.LPG3300.model;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Lpg3300cjdr01Model {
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
}
