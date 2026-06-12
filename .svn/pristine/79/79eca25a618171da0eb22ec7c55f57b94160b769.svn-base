package com.example.demo.machineDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("DEVICE_CURRENT_STATUS")
public class DeviCurrentStatus {

    /*
    **UUID
    * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //部门ID
    private String deptId;

    //设备编号
    private  String equiId;

    //设备型号
    private String mModel;

    //设备名称
    private String mName;

    //设备别名
    private String mAnotherName;

    //工作中心编码
    private String fNumber;

    //工作中心名称
    private String fName;

    //设备状态
    private String mStatus;

    //主轴实际转速
    private String actSpeed;

    //主轴设定转速
    private String cmdSpeed;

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

    //创建人
    private String createdBy;

    //创建时间
    private Date createdTime;

    //更新人
    private String updatedBy;

    //更新时间
    private Date updatedTime;
}
