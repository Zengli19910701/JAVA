package com.example.demo.erp.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("T_MM_PlannedOrder")
public class PlannerOrder {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String fid;

    //单据编号
    private String fnumber;
    //项目名称
    private String cfproname;
    //图号
    private String cfdrawingno;
    //BOM序号
    private String cfbomseq;
    //数量
    private String fqty;
    //净重
    private double cfnetweight;

}
