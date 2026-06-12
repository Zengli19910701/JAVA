package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//工序检验模板主表
@Data
@TableName("WS_CHECKMODEL")
public class WsCheckMod {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //模板编码
    private String modelcode;
    //模板名称
    private String modelname;
    //图号
    private String arcodice;
    //工序编码
    private String opcodice;
    //工序号
    private String gxseq;
    //创建人
    private String creater;
    //创建日期
    private Date createtime;
}
