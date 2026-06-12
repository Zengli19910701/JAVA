package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

//派工单件信息表
@Data
@TableName("WS_PROCESSSINGLE")
public class WsProSingle {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    // 单件ID 关联BAS_SINGLEINFO
    private String osId;
    //派工单ID 关联WS_ORDERJOBS
    private String laId;
    //报工表ID
    private String fbId;
    //单件状态 0/提交首件检验,5/首件通过,10/首件不通过,15/自检中,20/专检中,25/流检中,35/返工,40/返修
    private String olsStatus;
    //专检结果是否合格  合格/不合格
    private String olsResult;
    //返工次数
    private int fgTimes;
    //不合格次数
    private int bhTimes;
    //自检结果是否合格  合格/不合格
    private String selfresult;
    //自检人
    private String selfchecker;
    //专检人
    private String checker;
     //入库数量
    private double inqty;

}
