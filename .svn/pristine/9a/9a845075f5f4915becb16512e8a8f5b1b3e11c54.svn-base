package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class MotoSeriCodeModel {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 序列号
     */
    private String cInvSN;

    /**
     * 物料编码
     */
    private String cInvCode;

    /**
     * 生产订单子件清单
     */
    private String modId;

    /**
     * 是否领用
     */
    private String isUsed;




}
