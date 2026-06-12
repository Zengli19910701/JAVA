package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("QMS_INSPECTION_SHEET_ITEM")
public class InspectionSheetItem {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 记录表ID
     */
    private String sheetId;
    /**
     * 检测工具
     */
    private String tools;
    /**
     *标准内容
     */
    private String standardContent;
    /**
     * 标准项目
     */
    private String description;
    /**
     * 结果
     */
    private String unit;
    /**
     * 结果
     */
    private String category;
    /**
     * 结果
     */
    private Integer radioResult;
    /**
     * 结果
     */
    private String inputResult;
}
