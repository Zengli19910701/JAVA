package com.example.demo.equipmentmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_equipmentmanage.t_zm_fault")
public class faultTask {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long id;

    private String deviceId;         //设备编号
    private String deviceName;         //设备名称
    private String faultDescription;         //故障描述
    private Long faultId;         //故障ID
    private String name;         //故障上报人姓名
    private Date reportDate;         //故障上报日期
    private String createdById;         //故障上报人工号（这里的ID指user表里的number工号）
    private String formStatus;         //单据状态（已发送|取消发送|自主维修|厂内组员维修中|自主维修结束|发送至规划部|故障消除|故障未消除|留存|
                                    //    外协和厂内人员合作维修|
                                    //    规划部提供技术方案和厂内人员合作维修|
                                    //    规划部判断结束
                                    //）
                                    //
                                    //    废弃（|规划部维修|规划部组员维修中|规划部维修结束）
    private String maintenanceTeamLeader;         //维修组组长姓名
    private String maintenanceTeamLeaderId;         //维修组组长工号
    private String selfMaintenance;         //维修组组长判断能否自主维修(0厂内自主维修|1规划部判断)
    private String comments;         //评价
    private String maintenanceRecord;         //维修记录
    private String selfMaintenance2;         //规划部判断能否自主维修(0设备保障中心提供技术支持|1外协维修)
    private String faultDisappearYesOrNo;         //故障是否消除（是|否）
    private String assignPeoplePlanningDepartmentTakeOrder;         //故障紧急程度（AAA）
    private String taskSuspendedOrOngoing;         //任务暂停/进行中
    private String maintenanceTaskFinish;         //维修是否结束(维修已结束|维修未结束|厂内维修结束转外协)
    private String deviceOtherName;         //设备别名
    private String repairPeopleQueue;         //维修人员队列
    private String deviceCategory;         //设备类别
    private String provisionalFlag;         //改为字符串 1 或 0
    private String deviceLocation;         //设备位置
    private String deviceDepartment;         //设备所属部门
    private String reporterRate;         //5#CutOffForReporterRate#5
    private String deviceModelNumber;         //设备型号
    private String technician;         //技术员(姓名-工号,姓名-工号,姓名-工号)
    private String technicianAction;         //技术员行为(2021-01-02 11:22:33#[姓名-工号]FINISH,2021-01-02 11:22:33#[姓名-工号]ASSIST)
                                    //    {//2021-08-03 lzw add | 记录技术员信息和行为 | 厂内自主维修
                                    //        User user = userService.get(request.getParameter("curUserNumId"));
                                    //        new_fault.setTechnician(new_fault.getTechnician() == null ? user.getUserName() + "-" + user.getUserNumber() : new_fault.getTechnician() + "," + user.getUserName() + "-" + user.getUserNumber());
                                    //        new_fault.setTechnician_action((new_fault.getTechnician_action() == null ? "" : new_fault.getTechnician_action() + ",") + df.format(new Date()) + "#[" + user.getUserName() + "-" + user.getUserNumber() + "]" + "SelfRepair");
                                    //    }
    private String faultDisappearDatetime;         //维修结束时间
    private String shutdownStatus;         //关机状态
    private String shutdownStatusDatetime;         //关机状态开始时间
    private String shutdownStatusDuration;         //关机状态持续时间
    private String reporterDepartment;         //上报者所属部门
    private String causeOfBroken;             //损坏原因
    private String repairApproach;             //维修途径
    private String sparePartInfo;             //备件信息
    private String outsideHelpClass;            //外部帮助类别
    private Boolean  comfirmOutsideHelp;            //确认外部帮助
}
