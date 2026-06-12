package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//工序设备领工信息表
@Data
@TableName("WS_PROCESSDEV")
public class WsProDev {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    //设备ID 关联BAS_DEVICE
    private String macodice;
    //工序ID 关联WS_ORDERJOBS
    private String laId;
    //修改时间
    private Date altertime;
}
