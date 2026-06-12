package com.example.demo.djgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("spring_partyaffair.t_publicity")
public class Publicity {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private long publicityId;
    private String deptName;//部门名称
    private long periodNum;//日期，如202309表示2023年9月
    private float innerPlan;//内宣计划数
    private float innerFinish;//内宣完成数
    private float innerRate;//内宣完成率
    private float videoPlan;//视频计划数
    private float videoFinish;//视频完成数
    private float videoRate;//视频完成率
}
