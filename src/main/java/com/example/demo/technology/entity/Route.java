package com.example.demo.technology.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("TEC_ROUTE")
public class Route {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 工艺路线编码
     */
    private String routenum;
    /**
     * 工艺路线名称
     */
    private String routename;
    /**
     * 分类-10-设计，20-制造
     */
    private String categoryid;
    /**
     * 隐藏标识
     */
    private String hideflag;
    /**
     * 生产订单号
     */
    private String smno;
    /**
     * 备注
     */
    private String remark;

}
