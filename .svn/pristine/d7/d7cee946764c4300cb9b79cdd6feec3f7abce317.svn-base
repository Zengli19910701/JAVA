package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("BAS_DEVICE")//设备信息表
public class BasDevice {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //设备编号
    private String deviceid;

    //固定资产编号
    private String assetid;

    //类别
    private String ftype;

    //设备名称
    private String fname;

    //设备型号
    private String fdevicemodel;

    //设备规格
    private String fdevicespecification;

    //控制系统
    private String fcontrolsystem;

    //设备别名
    private String fdeviceanothername;

    //设备所属部门
    private String department;

    //设备类型
    private String fdeviceclass;

    //基本计量单位_名称
    private String fbasemeasureunit;

    //是否关重机台
    private String fisprinciple;

    //是否数控
    private String fisdistribute;

    //转固日期
    private Date facceptancedate;

    //供货商
    private String fsupplier;

    //备注
    private String fremarks;

    //数据状态
    private String isseal;
    //设备状态
    private String status;
    //报警时间
    private Date alarmtime;
    //数控文件
    private String nc;
    //品牌
    private String pp;
    //工作台尺寸
    private String gztcc;
    //工作台承重
    private String gztcz;
    //x轴行程
    private String zxcx;
    //Y轴行程
    private String zxcy;
    //Z轴行程
    private String zxcz;
    //W轴行程
    private String zxcw;
    //主轴转速范围
    private String zzzssfw;
    //联动轴数
    private String ldzs;
    //X轴定位精度
    private String zdwddx;
    //Y轴定位精度
    private String zdwddy;
    //Z轴定位精度
    private String zdwddz;
    //W轴定位精度
    private String zdwddw;
    //X轴重复定位精度
    private String zcfdwddx;
    //Y轴重复定位精度
    private String zcfdwddy;
    //Z轴重复定位精度
    private String zcfdwddz;
    //W轴重复定位精度
    private String zcfdwddw;
    //最大切削长度
    private String zdtxcd;
    //最大切削直径
    private String zdqxzj;
    //工作台回转
    private String gzthz;
    //工件最大回转直径
    private String gjzdhzzj;
    //工件最大高度
    private String gjzdgd;
    //最大镗孔直径
    private String zdtkzj;
    //是否在用
    private String isused;
    //是否有效
    private String isvalue;
    //工时预警
    private String gsyj;
    //是否关重设备
    private String isgzdev;
    //恢复正常时间
    private String recovertime;
    //所属班组
    private String ssteam;
    //所属工作中心
    private String sswc;
    //所属工作中心编码
    private String sswcnum;
    //任务单号
    private String laid;
    //特殊设备：1/特殊设备,0/非特殊设备
    private String spcmark;
}
