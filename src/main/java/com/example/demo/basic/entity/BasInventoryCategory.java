package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("BAS_INVENTORY_CATEGORY")
public class BasInventoryCategory {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 种类名称
     */
    private String categoryName;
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
    private Integer categoryLevel;
    /**
     * 创建人ID
     */
    private String createUserId;
    /**
     * 创建人
     */
    private String createUserName;
    /**
     * 创建时间
     */
    private Date createTime;
}
