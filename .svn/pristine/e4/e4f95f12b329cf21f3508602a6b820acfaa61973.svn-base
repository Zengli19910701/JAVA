package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//设备记录交接表
@Data
@TableName("WS_DEVCHANGE")
public class WsDevChange {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String gfId;
    //交接班记录人员信息表ID 关联WS_WORKCHANGE_R
    private String grId;
    //设备编号 关联BAS_DEVICE
    private String maCodice;
    //班次
    private String groupType;
    //开始人员
    private String diMatricoBegin;
    //结束人员
    private String diMatricoEnd;
    //下班一副岗
    private String diMatricoJoin;
    //开始时间
    private Date timeBegin;
    //结束时间
    private Date timeEnd;
    //加工准备确认 1/是，0/否
    private int preparedProcess;
    //技术状态确认 1/是，0/否
    private int preparedTech;
    //半加工 1/是，0/否
    private int halfProcess;
    //设备是否正常 1/是，0/否
    private int fmIsNormal;
    //工序内容是否合理 1/是，0/否
    private int laIsRational;
    //跟到卡、工票、确认表、记录表是否齐全 1/是，0/否
    private int preparedCard;
    //工艺装备、专用刃量具是否符合要求 1/是，0/否
    private int conformDedicatedtool;
    //工艺文件是否齐全 1/是，0/否
    private int preparedCppdocu;
    //通用刃量具是否符合要求 1/是，0/否
    private int conformUniversaltool;
    //工艺装备、专用刃量具是否齐全 1/是，0/否
    private int preparedDedicatedtool;
    //上道工序复检内容是否合格 1/是，0/否
    private int lastlaIspass;
    //通用刃具、量具是否齐全 1/是，0/否
    private int preparedUniversal;
    //是否已装夹校正好 1/是，0/否
    private int zhuangjiaAdjust;
    //已完成的加工内容(或工步)
    private String finishedLacontent;
    //正在加工部位的当前尺寸
    private String processingpartMeasure;
    //报检情况
    private String checkSituation;
    //不合格内容描述
    private String descriDisqualification;
    //异常情况的具体描述
    private String descriAbnormal;
    //对确认为“否”的情况说明
    private String descriConfirmno;
    //其他需要交代的内容
    private String descriOther;
    //本班主岗
    private String diMatricoZhue;
    //本班副岗
    private String diMatricoFue;
    //空值1
    private String maUseratio;
    //下一班主岗
    private String diMatricoMain;
    //空值2
    private Date timeEndOperate;
}
