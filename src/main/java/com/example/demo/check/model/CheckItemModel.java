package com.example.demo.check.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;



@Data
public class CheckItemModel {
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
    //检验项的 种类名称
    private String categoryName;
    //检验项的 种类 sort_path
    private String sortPath;
}

