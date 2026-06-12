package com.example.demo.storage.model;

import lombok.Data;

import java.util.Date;


@Data
public class kniftoolslyjyModel {
    private String MAN;
    private String NAME;
    private String ERPCODE;
    private String JYQTY;
    private String LYQTY;
    private String MANUMBER;
    private String WLTOOLXH;
    private String WLTOOLGG;
    private String CREATEUSER;
    private Date CREATEDATE;

//    @JsonFormat(pattern ="yyyy-MM-dd HH:mm:ss")
//    private Date laDtinprv;

}
