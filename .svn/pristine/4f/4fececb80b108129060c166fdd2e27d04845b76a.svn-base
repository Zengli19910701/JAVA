package com.example.demo.equipmentmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_equipmentmanage.t_zm_fault_repairing_people_working_hours")
public class xtjs {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long id;

    private Long faultId;        //故障id
    private String recordThisTime;        //记载时间

    private String userName;        //用户姓名
    private String userNumber;        //用户工号
    private String workingHours;        //工时
    private String thisPeriodEndTime;        //结束时间
}
