package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BAS_ROUTEMATERIAL")
public class BasRouteMaterial {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工艺路线编码
     */
    private String routeId;

    /**
     * 工序ID
     */
    private String gxId;

    /**
     * 物料编码
     */
    private String cinvcode;

    /**
     * 物料名称
     */
    private String cinvname;
    /**
     * 规格型号
     */
    private String cinvstd;

    /**
     * 备注
     */
    private String remark;

    /**
     * 自制件，采购件
     */
    private String bself;
}
