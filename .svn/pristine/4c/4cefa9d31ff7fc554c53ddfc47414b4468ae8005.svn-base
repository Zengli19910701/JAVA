package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;


@Data
@TableName("Lavori")
public class Lavori {
    @TableId(type = IdType.UUID)
    private  Integer  laId;
    private  Integer   laStatus;
    private  Integer  IsPause;
    private  Float    cpRaTime;
    private  String   laCodseq;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private  Date     laDtinprv;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private  Date      laDtfiprv;
    private  String    moveMen;
    private  String    laQntprv;
    private  Character erpOrImport;
    private  Integer   laAuditStatus;
    private  String    departmentNo;
    private  String    olCodice;
}
