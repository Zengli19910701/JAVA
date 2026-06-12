package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("EquipmentBound")
public class EquipmentBound {
    @TableId(type = IdType.UUID)
    private  Integer id;
    private  String maCodice;
    private  String diCoddip;
}
