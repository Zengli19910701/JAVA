package com.example.demo.check.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class InspectionSheetItemModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    /**
     * 记录表ID
     */
    private String sheetId;
    /**
     * 检测工具
     */
    private String tools;
    /**
     * 频次
     */
    private String frequency;
    /**
     *标准内容
     */
    private String standardContent;
    /**
     * 备注
     */
    private String remark;
    /**
     * 标准项目
     */
    private String standardItem;
    /**
     * 结果
     */
    private String result;
}
