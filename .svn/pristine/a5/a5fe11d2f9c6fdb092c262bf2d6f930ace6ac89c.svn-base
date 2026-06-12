package com.example.demo.dataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("ZDSHIPS")
public class ZDShips {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //船舶ID
    private String shipid;

    //船舶名称
    private String shipname;

    //备注
    private String remark;
}
