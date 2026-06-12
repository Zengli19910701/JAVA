package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("Ware_Storage")
public class WareStorage {

    @TableId(type = IdType.UUID)
    private Integer WsId;
    private String arCodice;
    private String FSUser;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    protected Date CreateDate;
    protected Float qty;
    protected String CreateUser;
    private Integer wsStatus;
    private Integer whId;
    private String psName;
    private String ERP_Code;
    private String pickingNo;
    private String CoCodice;
    private String projectNumber;
    private String OLCodice;
    private String Note;
    private Integer BackQty;
    private String BackMan;
    private Date BackDate;
    private Integer isvalue;
    private String department;
    private String bzZrgh;
}
