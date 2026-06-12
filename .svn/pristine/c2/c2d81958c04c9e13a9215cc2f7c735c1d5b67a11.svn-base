package com.example.demo.basic.model;


import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

/**
 * BAS_WORKCENTER
 * @author 
 */
@Data
public class BasWorkcenterModel{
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

    //部门编号
    private String deptno;

    //部门名称
    private String deptname;

    //设备编号
    private String devnum;

    //设备名称
    private String devname;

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