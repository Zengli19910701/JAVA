package com.example.demo.station.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;


@Data
public class OperazioniTotalModel {
//    private String laStatusColor;
//    private String laStatusLabel;
    private  Integer  IsPause;
    private  Float    cpRaTime;
    private String olCodice;
    private String opCodice;    //工号
    private String opDesope;
    private  Integer  laId;
    private  String   laStatus;
    private  String   laStatuss;
    private  String rcCocodice;
    private String coDescom;
    private String cicliCodice;
    private  String SNODEID;
    private  String rcCodice;
    private String arCodice;
    private  String arDesart;
    private  String Weigh;
    private  String   laCodseq;
    private  String maDesmac;
    private String maCodice;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private  Date     laDtinprv;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private  Date      laDtfiprv;
    private  String    moveMen; //rc_qta
    private  String    laQntprv;
//    private  Date      FILEPATH;  不存在的表
//    private  String    FILEPATH;
//    private  Date      spName;
//    private  String    skName;
    private  Character erpOrImport;
    private String laEdition;
    private String orderno;
    private int Allow_Flag;
    private int a;
    private String opcodicezm; //
    private int ishf; //是否达到恢复条件

}
