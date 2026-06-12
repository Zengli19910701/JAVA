package com.example.demo.abnormal.model;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class AbnManagementModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //异常状态
    private String aStatus;

    //异常类型
    private String aType;

    //紧急程度
    private String emDegree;

    //发起人
    private String createUser;

    //发起时间
    private Date createTime;

    //异常描述
    private String aNote;

    //关联设备编号
    private String maCodice;

    //关联任务
    private String laId;

    //接收人
    private String acceptUser;

    //接收时间
    private Date acceptTime;

    //关闭时间
    private Date closeTime;

    //相关部门
    private String aDepts;

    //评价内容
    private String rateInfo;

    //评价分数
    private Double rateScore;

    //处理时间
    private Date dealTime;

    //处理方法
    private String dealNote;

    //接受任务
    private String st;

    //上报类型
    private String reportType;

    private String stop;

    //异常单号
    private String orderno;

//    private String fname;

//    private String department;

}
