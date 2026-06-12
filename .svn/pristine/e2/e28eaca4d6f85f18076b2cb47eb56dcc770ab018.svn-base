package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_STOCKINFO")
public class materialIn {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String wsId;
    /**
     * 物料编码
     */
    private String arCodice;
    /**
     * erpCode
     */
    private String erpCode;
    /**
     * 入库接收人
     */
    private String fsUser;
    /**
     * 创建时间
     */
    private Date createDate;
    /**
     * 数量
     */
    private Float qty;
    /**
     * 创建人(库房人员)
     */
    private String createUser;
    /**
     * 出入库状态
     */
    private Integer wsStatus;
    /**
     * 库房编码
     */
    private String whId ;
    /**
     * 库位编码
     */
    private String psName;
    private String pickingNo;
    private String coCodice;
    private String projectnumber;
    private String department;
    private String olCodice;
    private String note;
    private Float backQty;
    private String backMan;
    private Date backDate;
    private Integer dgjOutStatus;
    private Integer isTemporaryStatus;
    private Integer isvalue;
    private Integer isrk;

    private String startPosition;

    private String toPosition;
    private String tp;

    private String orderWms;
    private String laId;
    private Date rescinddate;
    private String plId;
    private String rescindman;
    private String tool;
    private Integer ispreview;

}

