package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("ALARMSHIPS")
public class AlarmShips {
    @Id
    @TableId(type = IdType.UUID)
    private  String  id;

    //船舶名称
    private String shipname;
    //设备点位编码
    private String devtagname;
    //开始报警时间
    private  String  startts;
    //报警次数
    private  int  alarming;
    //报警信息
    private String alarminfo;
    //岸基是否确认 0/未确认 1/已确认
    private  String  qrflag;
    //岸基确认时间
    private Date qrdate;
    //岸基确认人
    private String qrr;
    //备注
    private String bz;
    //结束报警时间
    private  String  endts;
    //报警状态 0/已结束，1/正在报警
    private String state;
}
