package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;



@Data
@TableName("QMS_CHECK_ITEM")
public class CheckItem {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 检验项名称
     */
    private String checkItemName;
    /**
     * 种类ID
     */
    private String categoryId;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;
    /**
     * 备注
     */
    private String remark;
}

