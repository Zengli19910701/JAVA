package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.demo.production.entity.WipTask;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("QMS_INSPECTION_SHEET")
public class QmsInspectionSheet {
    private static final long serialVersionUID=1L;

    @TableId(type = IdType.ID_WORKER_STR)
    private String id;

    private String taskId;

    private String inspectorId;

    private String inspectorName;

    private String inspectionResult;

    @JsonFormat(pattern ="yyyy-MM-dd")
    private Date inspectionTime;

    private String rectificationItem;

    private Integer category;

    private String nodeName;

    private String flowCode;

    private String repairId;

    @TableField(exist = false)
    private List<QmsInspectionSheetItem> qmsInspectionSheetItems;

    public QmsInspectionSheet(){}

    public QmsInspectionSheet(String sheetId, String taskId, String inspectorId, String inspectorName, Date inspectionTime, int category) {
        this.id=sheetId;
        this.taskId=taskId;
        this.inspectorId=inspectorId;
        this.inspectorName=inspectorName;
        this.inspectionTime=inspectionTime;
        this.category=category;
    }
}
