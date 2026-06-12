package com.example.demo.basic.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BAS_ROUTEINFO")
public class BasRouteInfo {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 路线编码
     */
    private String routeNum;

    /**
     * 路线名称
     */
    private String routeName;

    /**
     * 备注
     */
    private String remark;
    /**
     * 父ID
     */
    private String parentId;
    /**
     * 分类树路径

     */
    private String sortPath;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;
    /**
     * 分类层级
     */
    private Integer routeLevel;
}
