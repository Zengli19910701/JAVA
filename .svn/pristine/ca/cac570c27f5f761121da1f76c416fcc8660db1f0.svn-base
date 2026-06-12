package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("ALARM426")
public class Alarm426 {
    //设备ID
    private  String  devid;
    //设备模型ID
    private  String  devmodelid;
    //报警次数
    private  int  alarming;
    //开始报警时间
    private  String  startedts;
    //结束报警时间
    private  String  endedts;
    //设备数据
    private  String  devdata;
    //报警的类别:单点报警或者综合报警或者故障报警
    private  String  alarmca;
    //状态
    private  String  state;
    //用户设置的报警间隔(当此值不为0时,使用此值,否则使用ame中的interval作为报警间隔)
    private  int  custominterval;
    //关联的报警模型
    private  String  alarmmodelid;
    //报警记录ID
    @Id
    @TableId(type = IdType.UUID)
    private  String  alarmid;
    //修改时间
    private  String  modified;
    //报警信息
    private  String  alarminfo;
    //报警等级
    private  String  alarmlev;
    //报警责任人
    private  String  alarmzrr;
    //专家诊断ID
    private  String  zjzdid;
    //专家诊断结果
    private  String  zjzdjg;
    //评价ID
    private  String  pjid;
    //报警模块
    private  String  alarmtype;
    //点位编号
    private  String  tagnum;
    //设备名称
    private  String  devname;
    //是否确认 0/未确认 1/已确认
    private  String  qrflag;
    //确认时间
    private Date qrdate;
    //船舶名称
    private  String  shipname;
}
