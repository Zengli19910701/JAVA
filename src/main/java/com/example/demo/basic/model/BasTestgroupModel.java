package com.example.demo.basic.model;

import lombok.Data;
import java.util.Date;

/**
 * BAS_TESTGROUP
 * @author 
 */
@Data
public class BasTestgroupModel {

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