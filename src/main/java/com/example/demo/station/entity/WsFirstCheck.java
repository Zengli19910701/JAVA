package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//首检自检表
@Data
@TableName("WS_FIRSTCHECK")
public class WsFirstCheck {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    //工序检验表ID 关联WS_PROCESSCHECK
    private String pcId;
    //单件信息表ID  关联BAS_SINGLEINFO
    private String osId;
    //自检测量值
    private double selfval;
    //自检符号标识
    private String selfsymbol;
    //自检人
    private String selfer;
    //自检时间
    private Date selftime;
    //自检备注/结果
    private String selfrst;
    //自检状态 合格/不合格
    private String selfstatus;
    //检验测量值
    private double val;
    //检验符号标识
    private String symbol;
    //检验人
    private String checker;
    //检验时间
    private Date checktime;
    //检验备注/结果
    private String result;
    //检验状态 合格/不合格
    private String status;
    //返工次数
    private int fgcs;
    //自检专检是否一致 0/不是，1/是
    private String issame;
    //是否首检 0/不是，1/是
    private String isfirst;
    //工艺检验要求 0/自检，1/专检
    private String gyyq;

}
