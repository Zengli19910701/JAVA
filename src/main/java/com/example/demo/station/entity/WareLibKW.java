package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("Ware_Lib_KW")
public class WareLibKW {

    @TableId(type = IdType.UUID)
    private Integer KWID;
    private Integer whId;
    private String psName;
    private String arCodice;
    private Float  qty;
    private String  CoCodice;
    private Date  createDate;
    private Date LastDate;
    private String  note;
    private String   department;
}
