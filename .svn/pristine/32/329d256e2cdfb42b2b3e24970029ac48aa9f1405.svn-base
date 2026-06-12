package com.example.demo.afterservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_afterservice.t_attendance")
public class Attendance {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long attendanceId;			        //ID
    private String address;			            //打卡地点
    private Date attendanceDate;				//打卡时间
    private String attendanceNum;               //打卡编号
    private String remark;						//备注
    private Long userId;				        //打卡人
    private String attendanceType;				//
    private Long cityId;			            //
    private String position;					//
}
