package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("QMS_INSPECTION_SHEET")
public class InspectionSheet {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 任务ID
     */
    private String taskId;
    /**
     * 记录时间
     */
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date inspectionTime;
    /**
     * 检验员ID
     */
    private String inspectorId;
    /**
     * 检验雅安姓名
     */
    private String inspectorName;
    /**
     * 检验结果
     */
    private String inspectionResult;
    /**
     * 整改项
     */
    private String rectificationItem;
    /**
     * 检验类别
     */
    private Integer category;



    @TableField(exist = false)
    private String projectCode;
    @TableField(exist = false)
    private String orderNo;
    @TableField(exist = false)
    private String taskNo;
    @TableField(exist = false)
    private String inventoryNo;
    @TableField(exist = false)
    private String inventoryName;
    @TableField(exist = false)
    private String processNo;
    @TableField(exist = false)
    private String processName;


}
