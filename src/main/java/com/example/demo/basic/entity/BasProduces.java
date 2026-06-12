package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("BAS_PRODUCES")//产成品信息
public class BasProduces {
    /**
     * 主键,产品编码
     */
    @Id
    @TableId(type = IdType.UUID)
    private String pronumber;
    /**
     * 产品名称
     */
    private String proname;
    /**
     * 规格型号
     */
    private String ggxh;
    /**
     * 产品类别
     */
    private String typenumber;
    /**
     * 产品类别_分类名称
     */
    private String typename;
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
    /**
     * 数据状态
     */
    private String datastatus;


}
