package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//配送信息主表
@Data
@TableName("ST_DISPATCH")
public class MesDispatch {
    /**
     * 主键-zm
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    //派工单号 关联WS_ORDERJOBS
    private String laId;
    //配送条码
    private String psCode;
    //创建时间
    private Date createtime;
    //创建人
    private String createman;
    //配送类型 ZPLJ/机加零件，ZPPT/配套件，ZPDGJ/刀工具
    private String psType;
    //条码状态 0/配送打包未结束，1/配送打包结束
    private int psStatus;
    //是否预览 0/生成，1/预览，2/配送
    private int ispreview;
    //接收人
    private String acceptman;
    //呼叫人
    private String hujiaoman;
    //计划开始时间
    private Date laDtinprv;
    //呼叫时间
    private Date hujiaodate;
    //配送状态 0/未配送，1/配送中，2/已配送
    private int psrStatus;
    //部门编号
    private String department;
    //接收时间
    private Date acceptdate;
}
