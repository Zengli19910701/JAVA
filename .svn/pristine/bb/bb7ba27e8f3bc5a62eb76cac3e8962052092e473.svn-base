package com.example.demo.logistics.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class ProjectModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private Integer projectId;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 项目编号
     */
    private String projectNumber;

    /**
     *项目状态
     */
    private String status;
}
