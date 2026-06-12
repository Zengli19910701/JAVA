package com.example.demo.aiControl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("WEB_Log")
public class getInterface {
    //Id
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    //主题
    private String title;
    //接口内容
    private String text;
    //结果
    private String note;
    //传递时间
    private Date createdate;
    //接口内容
    private String text2;
}
