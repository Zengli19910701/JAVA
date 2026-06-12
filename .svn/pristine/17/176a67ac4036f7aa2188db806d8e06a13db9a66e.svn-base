package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BAS_WORKDEV")//工作中心与设备信息表
public class BasWcDevice {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //设备编号
    private String devnum;

    //设备名称
    private String devname;

    //工作中心编号
    private String wcno;

    //工作中心名称
    private String wcname;

    private String deptnum;

}
