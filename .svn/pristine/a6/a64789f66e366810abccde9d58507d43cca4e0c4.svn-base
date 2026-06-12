package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("TEC_ROUTE_VERSION")
public class RouteVersion {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 存货ID
     */
    private String inventoryId;
    /**
     * 版本号
     */
    private String versionNo;
    /**
     * 版本名称
     */
    private String versionName;
    /**
     * 版本描述
     */
    private String versionDescription;
}

