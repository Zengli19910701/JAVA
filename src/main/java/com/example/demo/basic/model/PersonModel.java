package com.example.demo.basic.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class PersonModel {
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
     * 编码
     */
    private String code;
    /**
     * 姓名
     */
    private String name;
    /**
     * 曾用名,现存卡号
     */
    private String usedName;
    /**
     * 部门编码
     */
    private String deptcode;
    /**
     * 部门姓名
     */
    private String deptname;

}
