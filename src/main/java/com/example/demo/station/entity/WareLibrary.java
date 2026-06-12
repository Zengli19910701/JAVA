package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("Ware_Library")
public class WareLibrary {

    @TableId(type = IdType.UUID)
    private  Integer wlId;
    private  Integer whId;
    private  String arCodice;
    private  float qty;
    private Date createDate;
    private  Date LastModify;
    private  String note;
    private  String department;
}
