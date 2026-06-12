package com.example.demo.aps.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

//派工任务信息
@Data
@TableName("APS_WS_ORDERJOBS")
public class ApsManuProcess {
    /**
     * 主键-zm
     */
    @Id
    @TableId(type = IdType.UUID)
    private String laId;
    /**
     * 生产订单批次编号，关联WS_MANUBATCHS
     */
    private String olCodice;
    /**
     * 工序序号
     */
    private String laCodseq;
    /**
     * 工序编码，关联BAS_PROCESSES
     */
    private String opCodice;
    /**
     * 工序名称
     */
    private String opname;
    /**
     * 批次类型描述
     */
    private String tbCodice;
    /**
     * 版次
     */
    private String cicliCodice;
    /**
     *设备编号，关联BAS_DEVICE
     */
    private String maCodice;
    /**
     *设备名称
     */
    private String devname;
    /**
     *工作中心编码，关联BAS_WORKCENTER
     */
    private String clCodice;
    /**
     *计划数量
     */
    private double  laQntprv;
    /**
     *计划人工时间
     */
    private Date laOrelprv;
    /**
     *计划装夹时间
     */
    private Date laOreaprv;
    /**
     *计划设备时间
     */
    private Date laOremprv;
    /**
     *工序属性 机加工序、装配工序、检验工序
     */
    private String cpAttribute;
    /**
     * 计划操作者
     */
    private String laAddprv;
    /**
     * 注释
     */
    private String laNote;
    /**
     * 活动类型描述
     */
    private String laTipolav;
    /**
     * 确认数量
     */
    private double laQntcnf;
    /**
     *优先级
     */
    private String laPriorita;
    /**
     * 任务状态:5/未计划，10/已计划，15/已派工，20/已领取，
     * 23/暂停，25/加工开始，30/提交首检，35/首检不通过，
     * 40/首检通过，45/提交专检，48/正在专检，50/任务完成
     */
    private String laStatus;
    /**
     *工序/工步内容
     */
    private String laContent;
    /**
     * 部门编号
     */
    private String departmentno;
    /**
     * 批次数量
     */
    private double laQntbch;
    /**
     *计划开始日期
     */
    private Date laDtinprv;
    /**
     *计划结束日期
     */
    private Date laDtfiprv;
    /**
     *领取时间
     */
    private Date receivedate;
    /**
     *领取人
     */
    private String receiveMan;
    /**
     *实际加工开始日期
     */
    private Date factStart;
    /**
     *实际加工结束时间
     */
    private Date factEnd;
    /**
     *手动派工操作时间
     */
    private Date laUpdatetimeSd;
    /**
     *派工人
     */
    private String paigongren;
    /**
     * 工人点击首检时间
     */
    private Date checkfirstGrdate;
    /**
     * 提交首检时间
     */
    private Date checkfirstdate;
    /**
     * 检验员点击首检时间
     */
    private Date checkfirstJyyStartdate;
    /**
     * 完成首检时间
     */
    private Date checkfirstJyyEnddate;
    /**
     * 开始自检时间
     */
    private Date checkbefStartdate;
    /**
     * 报检时间（提交专检时间
     */
    private Date checkbefdate;
    /**
     * 检验员点击专检时间
     */
    private Date checkzjJyyStartdate;
    /**
     * 完成专检时间
     */
    private Date checkzjJyyEnddate;
    /**
     * 检验时间（第一个检验的时间）
     */
    private Date checkdate;
    /**
     * 关键/非关键工序 0/非关键，1/关键
     */
    private String cpIsKey;
    /**
     *定额准备工时（h）
     */
    private double cpRaReTime;
    /**
     *定额单件工时（h）
     */
    private double cpRaTime;
    /**
     *排产准备工时（h）
     */
    private double cpPcReTime;
    /**
     *排产单件工时（h）
     */
    private double cpPcTime;
    /**
     *标识:工序/工步
     */
    private String cpFlag;
    /**
     *协作属性 产协、外包、自制
     */
    private String cpSynergic;
    /**
     *程序号
     */
    private String nc;
    /**
     *资料编号
     */
    private String datanum;
    /**
     *合格数
     */
    private int goodQty;
    /**
     * 不合格数
     */
    private int unlessQty;
    /**
     *报废数
     */
    private int badQty;
    /**
     *让步使用数
     */
    private int rbQty;
    /**
     *返修数
     */
    private int repairQty;
    /**
     *返工数
     */
    private int backQty;
    /**
     *加工阶段
     */
    private String stage;
    /**
     *齐套准备状态 0/未准备，1/已准备
     */
    private String prepareStatus;
    /**
     *暂停状态 0/未暂停，1/已暂停
     */
    private String stopStatus;
    /**
     *工序/工步图片
     */
    private String laImage;
    /**
     *巡检暂停标志 0/未暂停，1/已暂停
     */
    private String xjStatus;
    /**
     * 所属工序
     */
    private String parentLaCodseq;
    /**
     * 工具工装准备状态 0/未准备，1/已准备
     */
    private int fmStatus;
    /**
     * 材料准备状态 0/未准备，1/已准备
     */
    private int mStatus;
    /**
     *允许领取 0/不允许，1/允许
     */
    private int allowFlag;
    /**
     * 第三方检验费用单位
     */
    private String checkFeedUnit;
    /**
     * 第三方检验费用
     */
    private double checkFeed;
    /**
     *第三方检验人
     */
    private String checkMan;
    /**
     * 转运人
     */
    private String moveMen;
    /**
     * 节点id（工艺路线编码）
     */
    private String snodeid;
    /**
     * 检验组编号，关联BAS_TESTGROUP
     */
    private String checkGroup;
    /**
     * 返工次数
     */
    private int fgTimes;
    /**
     * 返修通知单号
     */
    private String repairlistNo;
    /**
     * 是否返修工艺
     */
    private String isRepair;
    /**
     * 生产准备单件强控完成标志 0/未完成；1/完成
     */
    private int sczbDjReady;
    /**
     *生产准备齐套强控完成标志 0/未完成；1/完成
     */
    private int sczbQtReady;
    /**
     *MES准备工时（h）
     */
    private double mesZbtime;
    /**
     *返修人
     */
    private String createuser;
    /**
     *返修时间
     */
    private Date createtime;
    /**
     *停工专用标识 0/正常；1/停工
     */
    private int lockoutFlag;
    /**
     *试验委托结束时间
     */
    private Date sywtendTime;
    /**
     *APS派工操作时间
     */
    private Date laUpdatetime;
    /**
     *专检结束状态 0/未结束，1/已结束
     */
    private int zjFinishStatus;
    /**
     * 临时工序新增标识 0/原始工序，1/新增工序
     */
    private int lsLaaddflag;
    /**
     * 新增工序备注
     */
    private String laChangenote;
    /**
     * APS导入时间（排产下达时间）
     */
    private Date laApsPs;
    /**
     * 计划开始时间(用于APS计划执行率统计的)
     */
    private Date laApsJhks;
    /**
     * 计划结束时间(用于APS计划执行率统计的)
     */
    private Date laApsJhjs;
    /**
     * 插单原因
     */
    private String chadanyy;
    /**
     * 派工审核状态
     */
    private String laAuditStatus;
    /**
     * 备注
     */
    private String bz;

    /**
     * 批量完工标识 0/未完工，1/已完工
     */
    private int groupshiftFinish;
    /**
     * 是否装配配送
     */
    private int isZpps;
    /**
     * 忽略状态 0/不忽略，1/忽略
     */
    private String abnormalState;
    /**
     *强制完工人
     */
    private String forcer;
    /**
     *队伍Id
     */
    private String sqId;
    /**
     * 检验员
     */
    private String checker;
    /**
     * 派工状态  1/保存，2/提交，3/审核，4/关闭
     */
    private String pgstatus;

    /**
     * APS排程属性
     */
    /**
     * 排程开始时间
     */
    private Date scheduleBeginTime;
    /**
     * 排程结束时间
     */
    private Date scheduleEndTime;
    /**
     * 排程开始时间_临时
     */
    private Date scheduleBeginTimeTemp;
    /**
     * 排程结束时间_临时
     */
    private Date scheduleEndTimeTemp;

    /**
     * 设备
     */
    private String equipment;
    /**
     * 设备_临时
     */
    private String equipmentTemp;
    /**
     * 上道工序
     */
    private String prevProcess;
    /**
     * 下道工序
     */
    private String nextProcess;
    /**
     * 锁定标识
     */
    private int isLocked;
    /**
     * 生产订单排程状态标识 05/未分派，10/待分派，15/已分派
     */
    private String  scheduleOrderStatus;
}
