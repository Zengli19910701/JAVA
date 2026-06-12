package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("LA_FAFM")//工序工装
public class LaFafm {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 任务ID
     */
    private String laid;
    /**
     * 工具
     */
    private String macodice;
    /**
     * 数量
     */
    private Integer qty;
    /**
     * 备注
     */
    private String note;
    /**
     * 备注1
     */
    private String note1;
    /**
     * 物料编码
     */
    private String mnum;
    /**
     * ERP条码
     */
    private String erpcode;
    /**
     * 实际工具
     */
    private String factmacodice;
    /**
     * 工装数量
     */
    private int fmnum;
    /**
     * 转运人
     */
    private String moveman;
    /**
     * 配送时间
     */
    private Date movetime;
    /**
     * 标示
     */
    private String isflag;
    /**
     * 返修人
     */
    private String createuser;
    /**
     * 返修时间
     */
    private Date createtime;
}
