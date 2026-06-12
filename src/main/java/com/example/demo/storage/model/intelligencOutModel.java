package com.example.demo.storage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class intelligencOutModel {

    private String kcId;

    private Integer whId;

    private String department;

    private String psName;
    /**
     * 物料编码
     **/
    private String arCodice;
    /**
     * 物料号/零件图号
     **/
    private String mNo;
    /**
     * 物料名称
     */
    private String mName;
    /**
     * 工号
     **/
    private String coCodice;
    /**
     * 批次号
     **/
    private String olCodice;
    /**
     * ERP条码
     **/
    private String erpCode;
    /**
     * 数量
     **/
    private Float qty;
    /**
     * 计量单位
     **/
    private String jldw;
    /**
     * 创建时间
     **/
    private Date createtime;
    /**
     * 修改时间
     **/
    private Date lasttime;
    /**
     * 是否预览
     **/
    private Integer ispreview;
    /**
     * 托盘编码
     **/
    private String tp;
    private String ggxh;
    private Float outqty;
    private String mdzd;
    private String inqty;


}
