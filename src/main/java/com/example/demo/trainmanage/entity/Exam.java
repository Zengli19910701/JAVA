package com.example.demo.trainmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("spring_trainmanage.t_topics")
public class Exam {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long id;				//试题编号
    private long topicId;			//试题编号
    private String content;		    //试题内容
    private String typea;			//选项A
    private String typeb;			//选项B
    private String typec;			//选项C
    private String typed;			//选项D
    private String typee;			//选项E
    private String typef;			//选项F
    private String typeg;			//选项G
    private String typeh;			//选项H
    private String typei;			//选项I
    private String typej;			//选项J
    private String typek;			//选项K
    private String typel;			//选项L
    private String type;			//试题类型：单选题、多选题、判断题
    private String ans;			    //答案
    private String bz;			    //备注
    private int qz;			        //权重
    private int cs;			        //命中次数
    private long xh;			    //题号：题型中的顺序号
    private String topic;			//题目主题
}
