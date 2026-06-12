package com.example.demo.djgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("spring_partyaffair.t_partydaycontent")
public class PartydayContent {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private long contentId;
    private String category;
    private String contentDesp;
    private String remark;
    private String userId;

    private long fileId;
    private long partydayId;
}
