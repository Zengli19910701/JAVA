package com.example.demo.afterservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_afterservice.t_planlog")
public class PlanLog {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long logId;			             //ID
    private Date finishDate;			     //预计完工时间
    private String logContent;				//日志内容
    private String remark;					//备注
    private Date reportDate;				//填报日期
    private Long userId;				    //填报人
    private Long planId;			        //
}
