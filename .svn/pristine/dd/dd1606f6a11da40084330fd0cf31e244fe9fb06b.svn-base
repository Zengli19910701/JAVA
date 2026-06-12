package com.example.demo.basic.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("BAS_TESTGROUP")
public class BasTestgroup {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //部门编号
    private String deptno;

    //部门名称
    private String deptname;

    //检验组编号
    private String testgroupno;

    //检验组名称
    private String testgroupname;

    //备注
    private String remark;

    /**
     * 创建人ID
     */
    private String createUserId;

    /**
     * 创建人
     */
    private String createUserName;

    /**
     * 创建时间
     */
    private Date createTime;
}
