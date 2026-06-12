package com.example.demo.trainmanage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class PapersModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long id;				    //id
    private String pname;		    //试卷名称
    private String bz;			    //备注
    private String pId;			    //试卷编号
    private int plimit;			    //答题时间：分钟
    private long creater;			//创建人ID
    private String creat;			//创建人姓名
    private Date createtime;		//创建时间
    private Date effecttime;		//生效时间
    private Date invalidtime;		//失效时间
    private String ranges;			//答题范围
    private int smodel;			    //单选题道数
    private int mmodel;			    //多选题道数
    private int pmodel;			    //判断题道数
    private float sfs;			    //单选题单题分数
    private float mfs;			    //多选题单题分数
    private float pfs;			    //判断题单题分数
    private int zs;			        //总分
    private String topic;			//题库主题
    private int hgfs;			    //合格分数
    private String lx;			    //生成类型：手工/自动

    /**
     * 考试开始时间日期范围
     */
    private String [] datelist;
}
