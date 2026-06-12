package com.example.demo.technology.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class RouteMaterialModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     *BOM树的材料的ID
     */
    private String materialNodeId;
    /**
     * 工艺路线的工序ID
     */
    private String tecRouteId;
    /**
     * 存货ID
     */
    private String inventoryId;
    /**
     * 数量
     */
    private Float num;

    private String inventoryNo;
    private String inventoryName;
    private String mainUnit;
    private String type;
    private Integer isSelfMade;

}
