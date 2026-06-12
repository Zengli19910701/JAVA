package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("APS_BAS_WORKDEV")
public class ApsBasWcDevice {
//    /**
//     * 主键
//     */
//    @Id
//    @TableId(type = IdType.UUID)
//    private String id;
//
//    //设备编号
//    private String maCodice;
//
//    //设备名称
////    private String maDesmac;
//
//    //工作中心编号
//    private String clCodice;
//
//    //工作中心名称
////    private String clDescdl;
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //设备编号
    private String devnum;

    //设备名称
    private String devname;

    //工作中心编号
    private String wcno;

    //工作中心名称
    private String wcname;

}






