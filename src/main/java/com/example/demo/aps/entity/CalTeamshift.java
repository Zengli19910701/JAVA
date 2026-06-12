package com.example.demo.aps.entity;

//import com.ktg.common.annotation.Excel;
//import com.ktg.common.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 班组排班对象 cal_teamshift
 * 
 * @author yinjinlu
 * @date 2022-06-11
 */
public class CalTeamshift implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 流水号 */
    @TableId(type = IdType.ID_WORKER_STR)
    private String recordId;

    /** 日期 */
    private String theDay;

    /** 班组ID */
//    @Excel(name = "班组ID")
    private String teamId;

    /** 班组名称 */
//    @Excel(name = "班组名称")
    private String teamName;

    /** 班次ID */
//    @Excel(name = "班次ID")
    private String shiftId;

    /** 班次名称 */
//    @Excel(name = "班次名称")
    private String shiftName;

    /** 序号 */
//    @Excel(name = "序号")
    private Long orderNum;

    /** 计划ID */
//    @Excel(name = "计划ID")
    private String planId;

    private String calendarType;

    /** 轮班方式 */
//    @Excel(name = "轮班方式")
    private String shiftType;

    /** 预留字段1 */
    private String attr1;

    /** 预留字段2 */
    private String attr2;

    /** 预留字段3 */
    private Long attr3;

    /** 预留字段4 */
    private Long attr4;

    /** 备注 */
    private String remark;

    private String createBy;

    private String updateBy;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;
    public void setRecordId(String recordId)
    {
        this.recordId = recordId;
    }

    public String getRecordId()
    {
        return recordId;
    }
    public void setTheDay(String theDay)
    {
        this.theDay = theDay;
    }

    public String getTheDay()
    {
        return theDay;
    }
    public void setTeamId(String teamId)
    {
        this.teamId = teamId;
    }

    public String getTeamId()
    {
        return teamId;
    }
    public void setTeamName(String teamName) 
    {
        this.teamName = teamName;
    }

    public String getTeamName() 
    {
        return teamName;
    }
    public void setShiftId(String shiftId)
    {
        this.shiftId = shiftId;
    }

    public String getShiftId()
    {
        return shiftId;
    }
    public void setShiftName(String shiftName) 
    {
        this.shiftName = shiftName;
    }

    public String getShiftName() 
    {
        return shiftName;
    }
    public void setOrderNum(Long orderNum)
    {
        this.orderNum = orderNum;
    }

    public Long getOrderNum()
    {
        return orderNum;
    }
    public void setPlanId(String planId)
    {
        this.planId = planId;
    }

    public String getPlanId()
    {
        return planId;
    }
    public void setShiftType(String shiftType) 
    {
        this.shiftType = shiftType;
    }

    public String getCalendarType() {
        return calendarType;
    }

    public void setCalendarType(String calendarType) {
        this.calendarType = calendarType;
    }

    public String getShiftType()
    {
        return shiftType;
    }
    public void setAttr1(String attr1) 
    {
        this.attr1 = attr1;
    }

    public String getAttr1() 
    {
        return attr1;
    }
    public void setAttr2(String attr2) 
    {
        this.attr2 = attr2;
    }

    public String getAttr2() 
    {
        return attr2;
    }
    public void setAttr3(Long attr3) 
    {
        this.attr3 = attr3;
    }

    public Long getAttr3() 
    {
        return attr3;
    }
    public void setAttr4(Long attr4) 
    {
        this.attr4 = attr4;
    }

    public Long getAttr4() 
    {
        return attr4;
    }

    @Override
    public String toString() {
        return "CalTeamshift{" +
                "recordId=" + recordId +
                ", theDay=" + theDay +
                ", teamId=" + teamId +
                ", teamName='" + teamName + '\'' +
                ", shiftId=" + shiftId +
                ", shiftName='" + shiftName + '\'' +
                ", orderNum=" + orderNum +
                ", planId=" + planId +
                ", calendarType='" + calendarType + '\'' +
                ", shiftType='" + shiftType + '\'' +
                ", attr1='" + attr1 + '\'' +
                ", attr2='" + attr2 + '\'' +
                ", attr3=" + attr3 +
                ", attr4=" + attr4 +
                '}';
    }
}



