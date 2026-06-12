package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("CHECK_MACHINE_LIST")
public class CheckMachineList {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 任务ID
     */
    private String laid;

    /**
     * 单件ID
     */
    private String osid;

    /**
     * 量具编码
     */
    private String checkmcode;

    /**
     * 上次检验日期
     */
    @JsonFormat(pattern ="yyyy-MM-dd")
    private Date lastcheckdate;

    /**
     * 下次检验日期
     */
    @JsonFormat(pattern ="yyyy-MM-dd")
    private Date nextcheckdate;

    /**
     * 检验周期
     */
    private String checkperiod;

    /**
     * 序号
     */
    private Integer orderno;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    private Date createdTime;

    /**
     * 来源
     */
    private String ly;

}

