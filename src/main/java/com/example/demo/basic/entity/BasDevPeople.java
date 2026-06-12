package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("BAS_DEVPERSON")//设备与人员信息表
public class BasDevPeople {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //设备编号
    private String devnum;

    //人员编号
    private String personid;

    //人员名称
    private String personname;

    //创建日期
    private Date creatime;

    //创建人员
    private String creator;
}
