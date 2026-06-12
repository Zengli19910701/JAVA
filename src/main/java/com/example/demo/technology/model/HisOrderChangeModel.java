package com.example.demo.technology.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import javax.persistence.Id;
import java.util.Date;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HisOrderChangeModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工号名称
     */
    private String projectname;

    /**
     * 工号编码
     */
    private String projectno;

    /**
     * 生产订单号
     */
    private String scnum;

    /**
     * 错误级别
     */
    private String errorlevel;

    /**
     * 错误原因
     */
    private String errreason;

    /**
     * XML文本
     */
    private String xmlcontent;

    /**
     * 错误状态
     */
    private String errstatus;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

}