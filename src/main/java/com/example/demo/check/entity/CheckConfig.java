package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("BD_MeaJD_CheckConfig")
public class CheckConfig {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 量具编码
     */
    private String barcode;

    /**
     * 量具名称
     */
    private String madesmac;

    /**
     * 检定状态
     */
    private String checkstatus;

    /**
     * 上次检验日期
     */
    private Date lastcheckdate;

    /**
     * 下次检验日期
     */
    private Date nextcheckdate;

    /**
     * 检验周期
     */
    private String checkperiod;

    /**
     * 使用部门
     */
    private String useddept;

    /**
     * 型号
     */
    private String xh;

    /**
     * 规格
     */
    private String gg;

}

