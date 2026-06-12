package com.example.demo.trainmanage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class StudentModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long trainroleId;				//培训角色id
    private String trainRoleName;		    //培训角色名称
    private String trainRoleNum;			//培训角色编号

    private String deptid;			    //部门id
    private String deptnum;			    //部门编号
    private String deptname;			//部门名称
    private String studentid;			//学生id
    private String studentnum;			//学生工号
    private String studentname;			//学生名称
}
