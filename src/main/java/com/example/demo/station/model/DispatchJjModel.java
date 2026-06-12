package com.example.demo.station.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;


@Data
public class DispatchJjModel {
    private String arDesart;
    private String drawno;
    private String MaterialSpec;
    private String bomCLPH;
    private Integer dbQtanec;
    private Integer qty;
    private Integer qtyPs;
    private Integer laId;
    private Integer id;
    private String arUdm2;
    private Integer startNum;
    private Integer endNum;
//    @JsonFormat(pattern ="yyyy-MM-dd HH:mm:ss")
//    private Date laDtinprv;

}
