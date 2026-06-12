package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_PICKMATERIALS")
public class pickingList {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String plId;
    /**
     * 领料单号
     */
    private String pickingNo;
    /**
     * 物料编码
     */
    private String arCodice;
    private Float qty;
    private String replacename;
    private Float replaceqty;

    private String replaceArFiglio;
    private String replaceArDesart;
    private String replaceMaterialSpec;
    private String replaceArUdm;
    private String replaceClph;
    private String replaceMaterialSize;
    private Float replaceMaterialQty;
    private String replaceIsGeneral;

    private String lbId;
    private Integer pStatus;
    private String note;
    private Integer isIn;
    private Date createDate;
    private String createMan;
    private Float argeeQty;
    private Date argeeDate;
    private String pickingShr;
    private Date pickingShtime;
    private String jyr;
    private Date jytime;

}

