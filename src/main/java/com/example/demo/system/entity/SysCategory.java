package com.example.demo.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

@Data
@TableName("sys_category")
public class SysCategory {

  /**
   * 主键
   * */
  @TableId(type = IdType.UUID)
  private String id;
  /**
   * 父级节点
   * */
  private String pid;
  /**
   * 类型名称
   * */
  private String name;
  /**
   * 类型编码
   * */
  private String code;
  /**
   * 创建人
   * */
  private java.lang.String createBy;
  /**
   * 创建日期
   * */
  @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
  @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
  private java.util.Date createTime;
  /**
   * 更新人
   * */
  private String updateBy;
  /**
   * 更新日期
   * */
  @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
  @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
  private Date updateTime;
  /**
   * 所属部门
   * */
  private String sysOrgCode;
  /**
   * 是否有子节点
   * */
  private String hasChild;

}
