package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("OrdiniDiLavoro")
public class OrdiniDiLavoro {

    @TableId(type = IdType.UUID)
    private String olCodice;
    private Integer rcId;
    private String arCodice;
    private String ol_status;
}
