package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("DEV_HIS_DATA")//数据表模型
public class CargoHistoryStatus {

    /*
    **UUID
    * 主键//模型ID
     */
    @Id
    @TableId(type = IdType.UUID)
    private String MODEL_ID;

    //设备类型
    private  String DEV_TYPE;


    /*
     **UUID
     * 主键//属性名称
     */
    @Id
    @TableId(type = IdType.UUID)
    private String PROPERTY_ID;

    //点位编号
    private String TAGNUM;

    //点位名称
    private String TAGNAME;

    //主轴负载
    private String  driverLoad;

    //主轴电流
    private String aaCur;

    //实际进给速度
    private String actFeedrate;

    //设备操作模式
    private String deviceMode;

    //当前程序名称
    private String progName;

    //当前报警号
    private String alarmNumber;

    //程序运行状态
    private String runStatus;

    //程序运行时间
    private String cycleTime;

    //通道2主轴实际转速
    private String actSpeed2;

    //通道2主轴负载
    private String driverLoad2;

    //通道2主轴电流
    private String aaCur2;

    //通道2实际进给速度
    private String actFeedrate2;

    //通道2设备操作模式
    private String deviceMode2;

    //通道2当前程序名称
    private String progName2;

    //通道2当前报警号
    private String alarmNumber2;

    //通道2程序运行状态
    private String runStatus2;

    //通道2程序运行时间
    private String cycleTime2;

    //设备离线状态
    private String commStatus;

    //创建人
    private String createdBy;

    //创建时间
    private Date createdTime;

    //更新人
    private String updatedBy;

    //更新时间
    private Date updatedTime;

    //事件时间
    private Date eventTime;
}
