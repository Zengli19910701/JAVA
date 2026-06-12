package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@TableName("Sczb_Dj")
@AllArgsConstructor
@NoArgsConstructor
public class SczbDj {

    @TableId(type = IdType.UUID)
    private Integer ID;
    private String olCodice;
    private Integer laId;
    private Integer osId;
    private String singleNo;
    private String MoveMan;
    private Date createtime;
}
