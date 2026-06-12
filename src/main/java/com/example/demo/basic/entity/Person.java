package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BD_PERSON_DOC")//人员信息表
public class Person {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 逻辑删除 0 否 1是
     */
    private int isDelete;
    /**
     * 姓名
     */
    private String name;
    /**
     * 曾用名,现存卡号
     */
    private String usedName;
    /**
     * 编码
     */
    private String code;
}
