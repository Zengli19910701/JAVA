package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("LA_PARTINFOIMAGE")//工序检验图片表
public class LaPartinfoImage {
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
     * 图片名称
     *
     */
    private String imgname;
    /**
     * 图片编码
     */
    private byte[] imgcode;
}
