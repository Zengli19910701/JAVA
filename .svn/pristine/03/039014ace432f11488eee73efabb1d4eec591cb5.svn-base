package com.example.demo.record.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class RecordMainModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    private String billnum;//单据编号
    private Date createtime;//创建时间
    private String createid;//创建人工号
    private String createor;//创建人名称
    private String jlbmc;//检验记录表名称
    private String zlbh;//资料编号
    private String ljbh;//零件编号
    private String gcbh;// 工程编号
    private String ljth;//零件图号
    private String clph;//材料牌号
    private String ljmc;//零件名称
    private String lph;//炉批号
    private String gxh;//工序号/工序名称
    private String bbh;//版本号
    private String zjxh;//质检序号
    private String zjmc;//质检名称
    private String zjbh;//质检编号
    private String zjyxq;//质检有效期
    private String zxh;//专检序号
    private String zmc;//专检名称
    private String zbh;//专检编号
    private String zyxq;//专检有效期
    private String ftmc;//附图名称

    /**
     * 日期范围
     */
    private String [] datelist;
    /**
     * 是否为模板：1是，0否
     */
    private int ismodel;
}
