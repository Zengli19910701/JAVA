package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("ST_STOCKTOTALS")
public class StStocktotals {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String wlId;

    /**
     * 库房编码
     **/
    private String whId;
    /**
     * 物料编码
     **/
    private String arCodice;
    /**
     * 数量
     **/
    private Float qty;
    /**
     * 创建时间
     **/
    private Date createDate;
    /**
     * 修改时间
     **/
    private Date lastDate;
    /**
     * 备注
     **/
    private String note;
    /**
     * 部门
     **/
    private String department;
    /**
     * 是否预览
     **/
    private Integer ispreview;


}
