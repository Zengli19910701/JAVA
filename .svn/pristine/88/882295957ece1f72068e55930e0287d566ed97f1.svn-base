package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BAS_PARTS")
public class BasParts {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 零部件编码
     */
    private String arcodice;
    /**
     * 零部件名称
     */
    private String ardesart;
    /**
     * 工程图号
     */
    private String drawno;
    /**
     * 分类_分类名称
     */
    private String type;
    /**
     * 物料属性_名称
     */
    private String property;
    /**
     * 数据状态
     */
    private String status;
}
