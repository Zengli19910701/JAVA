package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import javax.persistence.Id;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("COMPONENT_SAMPLE")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ComponentSample {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * ID
     */
    private String userId;

    /**
     * 人名
     */
    private String userName;

    /**
     * 部门ID
     */
    private String depId;

    /**
     * 部门
     */
    private String depName;

    /**
     * 工作流发起时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime applyTime;

    /**
     * 样品名称
     */
    private String name;

    /**
     * 备注
     */
    private String remark;

    /**
     * 工作流标识
     */
    private String flowCode;

    /**
     * 当前步骤名称
     */
    private String nodeName;

    /**
     * 名
     */
    @TableField(exist = false)
    private String fileNames;
    /**
     * 密级
     */
    private Integer secretLevel;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 创建人
     */
    private String createUser;

}