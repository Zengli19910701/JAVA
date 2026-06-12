package com.example.demo.record.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("RECORD_TABLE")//记录表表格信息
public class RecordTable {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    private String billnum;//单据编号
    private String parentId;//上级id
    private String jlbmcid;//检验记录表格ID
    private String name;//检验内容
    private String zjrecord;//自检记录
    private String rkljxh;// 入库检量具序号
    private String rkrecord;//入库检记录
    private String zljxh;//专检量具序号
    private String zrecord;//专检记录
    private String zconclusion;//专检结论
    private String zqz;//专检签字/章
    private String bz;//备注
}
