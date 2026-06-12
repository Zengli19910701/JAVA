package com.example.demo.logistics.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("spring_base.t_project")
public class Project {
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
