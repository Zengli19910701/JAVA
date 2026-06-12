package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description: TODO
 * @author: scott
 * @date: 2020年06月23日 18:01
 */
@Data
@TableName("aps_workadd_record")
public class ApsBasCalendar implements Serializable {
    private static final long serialVersionUID = 1L;

    /**id*/
    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    /**班组编号*/
    private String workteamNo;

    /**创建时间*/

    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date createTime;
    /**创建者*/

    private String createBy;
    /**备注*/

    private String comments;
    /**工作状态*/

    private  String workAddStatus;
    /**创建时间*/

    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date workDate;

}



