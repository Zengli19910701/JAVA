package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("WS_PROCESSREP")
public class WsProRep {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    //任务ID
    private String laId;
    //报工数
    private int qty;
    //报工工时(H)
    private double fbTime;
    //报工人
    private String fbMan;
    //报工时间
    private Date fbDate;
    //单件ID 关联BAS_SINGLEINFO
    private String osId;
    //所报单件号 P177816;P177817
    private String singleno;
    //创建人
    private String creater;
    //停工转用标识 0/正常，5/转用，10/代用
    private String zyFlag;
    //补报人
    private String bber;
    //任务单数量
    private int laqty;
    //是否跨月汇报工时，0/否，1/是
    private int isky;

}
