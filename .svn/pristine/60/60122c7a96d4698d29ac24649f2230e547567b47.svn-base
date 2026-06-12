package com.example.demo.trainmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_base.t_picture")
public class Picture {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long pictureId;        //文件id
    private String pictureName;    //文件名称
    private String pictureurl;     //文件URL
    private String remark;         //文件备注、存储路径
    private Date creatTime;        //创建时间
    private String fileType;       //文件类型
    private long flag;             //
    private String hash;           //
    private long size;             //
    private float duration;        //
}
