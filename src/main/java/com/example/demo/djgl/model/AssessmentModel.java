package com.example.demo.djgl.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class AssessmentModel {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private long assessmentId;
    /**
     * 扣分事项
     */
    private String assessContent;
    /**
     * 部门名称
     */
    private String assessName;
    /**
     * 月度
     */
    private Long periodNum;
    /**
     * 季度
     */
    private Long quarterNum;
    /**
     * 备注
     */
    private String remark;
    /**
     * 分数
     */
    private float score;
    /**
     * 部门id
     */
    private Long organizationId;
}
