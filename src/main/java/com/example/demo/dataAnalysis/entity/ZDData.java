package com.example.demo.dataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("ZDDATAS")
public class ZDData {

    /*
    **UUID
    * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //船舶ID
    private String shipid;

    //数据采集时间
    private  String ts;

    //原始记录
    private String recodes;

    //备注
    private String remark;
}
