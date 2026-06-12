package com.example.demo.dataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("ZDMODEL")
public class ZDmodel {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 船舶Id
     */
    private String shipid;

    /**
     * 点位编码
     */
    private String point;

    /**
     * 点位名称
     */
    private String pname;

    /**
     * 云平台点位编码
     */
    private String cloudp;
}
