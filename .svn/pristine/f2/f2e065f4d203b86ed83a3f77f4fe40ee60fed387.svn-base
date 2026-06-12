package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("APS_BAS_WORKCENTER")
public class ApsBasWorkcenter {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //工作中心编码
    private String wcno;

    //工作中心名称
    private String wcname;

    //部门编码
    private String deptno;

    //部门名称
    private String deptname;

    //备注
    private String remark;

    //是否关键中心(1/是，0/否)
    private String fiskeyworkcenter;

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
