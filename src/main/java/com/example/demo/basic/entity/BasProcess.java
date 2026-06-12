package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("BAS_PROCESSES")
public class BasProcess {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 工序编号
     */
    private String fnumber;
    /**
     * 工序名称
     */
    private String fname;
    /**
     * 工序类别
     */
    private String protype;
    /**
     * 隐藏标识
     */
    private Integer hideflag;
    /**
     * 备注
     */
    private String remark;

}

