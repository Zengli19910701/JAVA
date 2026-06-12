package com.example.demo.basic.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.apache.ibatis.type.Alias;

import javax.persistence.Id;
import java.util.Date;


@Data
@TableName("EquipmentBound")
@Alias("equipmentBounds")
public class EquipmentBound {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 设备编号
     */
    private String maCodice;

    /**
     * 员工工号
     */
    private String diCoddip;

    /**
     * 创建人ID
     */
    private String creatBy;

    /**
     * 创建时间
     */
    private Date creatTime;



}
