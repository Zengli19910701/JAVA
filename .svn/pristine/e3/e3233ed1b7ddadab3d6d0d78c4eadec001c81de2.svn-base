package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("LA_PARTOPINFO")//工序检验
public class LaPartopinfo {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 任务ID
     */
    private String laid;
    /**
     * 检验类型(检验内容、尺寸公差、形位公差)
     *
     */
    private String sftg;
    /**
     * 检测顺序
     */
    private int num;
    /**
     * 检验要求
     */
    private String jyinfo;
    /**
     * 标准值
     */
    private String jyname;
    /**
     * 最大值
     */
    private String jyinfomax;
    /**
     * 形位公差的标示
     */
    private int symbol;
    /**
     * 值1
     */
    private String value1;
    /**
     * 值2
     */
    private String value2;
    /**
     * 值3
     */
    private String value3;
    /**
     * 值4
     */
    private String value4;
    /**
     * 图片
     */
    private String img;
    /**
     * 特殊检验项
     */
    private String spcheckinfo;
    /**
     * 工步检验要求类型(1：只需要自检,2：需要自检+专检)
     *
     */
    private int gbchecktype;
    /**
     * 返修人
     */
    private String createuser;
    /**
     * 返修时间
     */
    private Date createtime;
}
