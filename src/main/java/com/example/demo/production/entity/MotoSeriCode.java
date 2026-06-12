package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("MOTOSERIALCODE")
public class MotoSeriCode {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 序列号
     */
    private String cinvsn;

    /**
     * 物料编码
     */
    private String cinvcode;

    /**
     * 生产订单子件清单
     */
    private String modid;

    /**
     * 是否领用
     */
    private String isused;
    



}
