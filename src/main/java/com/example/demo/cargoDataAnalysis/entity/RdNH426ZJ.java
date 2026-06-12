package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("RDNH426ZJ")
public class RdNH426ZJ {
    //时间戳Unix类型
    private  String  ts;
    //主机转速
    private  double  mainspeed;
}
