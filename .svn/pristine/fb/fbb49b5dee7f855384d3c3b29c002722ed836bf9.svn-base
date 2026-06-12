package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("ORG_DEPARTMENT")//部门信息表
public class BasDepartment {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //是否删除（0否1是）
    private int isDelete;

    //上级部门主键
    private String parentId;

    //所属集团主键
    private String groupId;

    //版本主键
    private String versionId;

    //所属组织主键
    private String organzationId;

    //部门名称
    private String name;

    //部门编码
    private String code;

    //创建用户id
    private String createUser;

    //创建时间
    private Date createTime;

    //更新时间
    private Date updateTime;

    //排序号
    private int sortIndex;

    //排序路径
    private String sortPath;

    //是否实体部门
    private int isEntity;

}
