package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

//交接班记录表
@Data
@TableName("WS_WORKCHANGE_LL")
public class WsWorkChangeLL {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String glId;
    //设备记录交接表ID 关联WS_DEVCHANGE
    private String gfId;
    //派工单号 关联WS_ORDERJOBS
    private String laId;
    //任务开始时间
    private Date timeBeginLa;
    //任务结束时间
    private Date timeEndLa;
    //上班时间
    private Date timeBegin;
    //下班时间
    private Date timeEnd;
    //持续时间
    private String timeDuration;
    //加班时间
    private String acquireHour;
    //类型
    private String type;
    //工时属于人
    private String diMatricoBegin;

}
