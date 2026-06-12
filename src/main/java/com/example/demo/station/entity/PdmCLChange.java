package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
@TableName("PdmCLChange")
public class PdmCLChange {
    @TableId(type = IdType.UUID)
    private Long id;
    private String laId;
    private String laEdition;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date LastUpdateTime;
    private  String LastUser;
}
