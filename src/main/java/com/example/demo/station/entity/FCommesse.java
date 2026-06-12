package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("FCommesse")
public class FCommesse {
    @TableId(type = IdType.UUID)
    private String coCodice;
    private String tfcCodice;
    private String ciCodice;
    private String coDescom;
}
