package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//交接班记录人员信息
@Data
@TableName("WS_WORKCHANGE_R")
public class WsWorkChangeRY {
    /**
     * 主键
     */
    @Id
   // @TableId(type = IdType.UUID)
    private String grId;
    //班次  白/中/夜
    private String groupType;
    //上班人
    private String diMatricoBegin;
    //下班人
    private String diMatricoEnd;
    //上班时间
    private Date timeBegin;
    //下班时间
    private Date timeEnd;
}
