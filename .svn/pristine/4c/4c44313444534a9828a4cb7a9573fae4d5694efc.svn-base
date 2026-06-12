package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//任务暂停恢复信息表
@Data
@TableName("WS_PROCESSPAUSE")
public class WsProPause {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    //任务ID 关联 WS_ORDERJOBS
    private String laId;
    //设备ID 关联BAS_DEVICE
    private String macodiec;
    //暂停前状态
    private String oldstatus;
    //暂停时间
    private Date ztsj;
    //恢复时间
    private Date hfsj;
    //备注
    private String reamrks;
    //暂停原因
    private String ztyy;
    //暂停人
    private String zter;
}
