package com.example.demo.logistics.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class TaskModel {
    /**
     * 主键,任务号
     */
    @Id
    @TableId(type = IdType.UUID)
    private Integer taskId;

    /**
     * 发起人ID
     */
    private Integer userId;

    /**
     * 任务编号
     */
    private String taskNumber;

    /**
     *任务类型
     */
    private String taskType;

    /**
     *任务类型
     */
    private String vehicleType;

    /**
     * 任务状态1
     */
    private String taskStatus;

    /**
     * 任务说明
     */
    private String taskDesc;

    /**
     * 发起人
     */
    private String sponsor;

    /**
     * 发起时间
     */
    private String calltime;

    /**
     * 部门id
     */
    private Integer deptmentId;

    /**
     * 发起部门
     */
    private String deptName;

    /**
     * 工号,项目号
     */
    private String projectNumber;

    /**
     * 装运货物名称
     */
    private String productName;

    /**
     * 图号
     */
    private String drawingNo;

    /**
     * 数量
     */
    private String qty;

    /**
     * 是否跨部门
     */
    private String tranType;

    /**
     * 接收部门ID
     */
    private String recDept;

    /**
     * 接收部门计划员ID
     */
    private String recPlanner;

    /**
     * 装运货物长度
     */
    private String productLength;

    /**
     * 装运货物宽度
     */
    private String productWidth;

    /**
     * 装运货物高度
     */
    private String productHight;

    /**
     * 装运货物重量
     */
    private String productWeight;

    /**
     * 起运库位
     */
    private String startPos;

    /**
     * 卸货库位
     */
    private String endPos;

    /**
     * 备注
     */
    private String distance;

    /**
     * 司机
     */
    private String driver;

    /**
     * 司机ID
     */
    private String driverId;

    /**
     * 接单时间
     */
    private String driverRecTime;

    /**
     * 到达起运点时间
     */
    private String loadBegTime;

    /**
     *
     */
    private String loadEndTime;

    /**
     * 到达卸货点时间
     */
    private String unloadBegTime;

    /**
     * 发起人卸货确认时间
     */
    private String unloadEndTime;

    /**
     * 转运时长
     */
    private String logisticsDur;

    /**
     *记录对操作人员的评价
     */
    private Integer logisticsRating;

    /**
     *任务评价
     */
    private Integer taskRating;

    /**
     *发起人取消流程中任务填写取消原因
     */
    private String cancelRea;

    /**
     *发起人取消流程中任务填写取消原因时间
     */
    private String cancelReaTime;

    /**
     *发起人电话
     */
    private String phonenumber;

    /**
     * 审核人
     */
    private String auditor;

    /**
     * 审核人id
     */
    private String auditorId;
    /**
     * 审核通过时间
     */
    private String auditTime;
    /**
     *审核不通过时间
     */
    private String unauditTime;

    /**
     *流程外原因提交
     */
    private String reasonSub;

    /**
     *流程外原因提交时间
     */
    private String reasubTime;

    /**
     *流程外审核人
     */
    private String approver;

    /**
     *流程外审核人
     */
    private String approverId;

    /**
     *流程外审核时间
     */
    private String approvalTime;

    /**
     *路桥费
     */
    private String roadroll;

    /**
     *起重工
     */
    private String craneman;

    /**
     *评价说明
     */
    private String ratingDescription;

    /**
     *佳安总调接单
     */
    private String receiveTime;

    /**
     *佳安总调接单人
     */
    private String receiver;

    /**
     *佳安总调接单人ID
     */
    private String receiverId;

    /**
     *佳安总调指派
     */
    private String selectTime;

    /**
     * 任务车辆
     */
    private Integer vehicleId;

    /**
     * 车型
     */
    private String vehicleName;

    /**
     *车辆型号
     */
    private String model;
    /**
     *跨区
     */
    private Integer regionRegionId;

    /**
     *回退人ID
     */
    private String backoffId;

    /**
     *司机回退总调原因填写
     */
    private String backoffRea;

    /**
     *司机回退总调时间
     */
    private String backoffTime;



    /**
     *总调指派ID
     */
    private String selectId;

    /**
     *完成转运标识
     */
    private String istransported;
    //增加转运员转运时长-单位(小时)：车间内———>转运员接单起 到 转运员完成任务； 佳安公司——->司机接单到司机卸货完成
    //增加转运员响应时长-单位(小时)：车间内———>发起人发单时间到司机(转运员)接单起；
    /**
     *响应时间
     */
    private String responTime;

    /**
     *转运时间
     */
    private String transTime;


    /**
     *预期转运时间
     */
    private String starttime;

//    spring_base.t_teamstation
    /**
     * 项目组id
     */
    private Integer teamstationId;
    /**
     * 项目组名称
     */
    private String teamstationName;

    /**
     *
     */
    private String isNeedHangChe;

    /**
     *
     */
    private String beginLocation;

    /**
     *
     */
    private String endLocation;

    /**
     *
     */
    private String isNeedHangCheXh;

    /**
     *
     */
    private String workjobId;

    /**
     * 搜索条件
     */
    private String search;
    /**
     * 日期范围
     */
    private String [] datelist;
}
