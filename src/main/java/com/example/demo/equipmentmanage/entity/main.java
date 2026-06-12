package com.example.demo.equipmentmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_equipmentmanage.t_maintaintask")
public class main {
    /**
     * 主键,保养id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long maintaintaskId;

    private String maintainType;        //保养类型
    private Date planBeginDate;        //保养开始时间
    private String taskStatus;        //保养情况
}
