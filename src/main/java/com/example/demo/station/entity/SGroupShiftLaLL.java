package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@TableName("S_GroupShift_La_LL")
@AllArgsConstructor
@NoArgsConstructor
public class SGroupShiftLaLL {
    @TableId(type = IdType.UUID)
    private Integer glId;
    private Integer gfId;
    private Integer laId;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date timeBeginLa;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date timeEndLa;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date timeBegin;
    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date timeEnd;
    private Integer timeDuration;
    private Float acquireHour;
    private Integer diMatricoBegin;
    private Integer Type;
}
