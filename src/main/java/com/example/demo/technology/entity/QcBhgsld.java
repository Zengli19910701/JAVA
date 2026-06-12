package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import javax.persistence.Id;
import java.time.LocalDateTime;

@Data
@TableName("QC_BHGSLD")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class QcBhgsld {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 订单号
     */
    private String scnum;

    /**
     * 工号编码
     */
    private String projectno;

    /**
     * 工号名称
     */
    private String projectname;

    /**
     * 批次号
     */
    private String rccodice;

    /**
     * 零部件编码
     */
    private String arudm;

    /**
     * 零件名称
     */
    private String ardesart;

    /**
     * 零件图号
     */
    private String arcodice;

    /**
     * 工序号
     */
    private String processxh;

    /**
     * 工序编码
     */
    private String processno;

    /**
     * 工序名称
     */
    private String processname;

    /**
     * 炉批号
     */
    private String batchno;

    /**
     * 报检部门名称
     */
    private String checkdeptname;

    /**
     * 报检部门编码
     */
    private String checkdept;

    /**
     * 批次数量
     */
    private String subqty;

    /**
     * 合格数量
     */
    private String goodqty;

    /**
     * 不合格数量
     */
    private String badqty;

    /**
     * 自检人
     */
    private String selfcheckman;

    /**
     * 专检人
     */
    private String zjcheckman;

    /**
     * 责任部门名称
     */
    private String respondeptname;

    /**
     * 责任部门编码
     */
    private String respondept;

    /**
     * 责任人
     */
    private String responman;

    /**
     * 不合格内容
     */
    private String unquacon;

    /**
     * 审理单号
     */
    private String unquaorderno;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

}