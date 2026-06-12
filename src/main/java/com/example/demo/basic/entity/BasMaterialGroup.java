package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("BD_MATERIALTYPE")
public class BasMaterialGroup {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String fid;

    /**
     * 物料分类编号
     */
    private String fnumber;

    /**
     * 物料分类名称
     */
    @lombok.Getter
    private String fnameL2;

    /**
     * 物料分类父节点ID
     */
    private  String fparentid;

    /**
     * 物料长编码
     */
    private  String flongnumber;

    /**
     * 隐藏标识
     */
    private Integer fdeletedstatus;

    /**
     * 分类层级
     */
    private Integer flevel;
    /**
     * 创建人ID
     */
    private String fcreatorid;

    /**
     * 创建时间
     */
    private Date fcreatetime;

    /**
     * 叶子节点
     */
    private Integer fisleaf;

}
