package com.example.demo.djgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_partyaffair.t_partyday")
public class PartydayMonth {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private long partydayId;
    private long month;
    private long year;
    private String remark;
    private long partyId;
}
