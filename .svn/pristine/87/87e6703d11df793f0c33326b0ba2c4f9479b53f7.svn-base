package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("SC_PLANORDERS")
public class PlanOrder {

    /**
     * 主键-zm
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 订单状态、描述
     */
    private Integer seq;
    /**
     * 工程编号
     */
    private String projectno;
    /**
     * 工程名称
     */
    private String projectname;
    /**
     * 工号交货期
     */
    private Date codtconfprv;
    /**
     * 生产订单号
     */
    private String scnum;
    /**
     * 节点ID
     */
    private String snodeid;
    /**
     * 二级部套编码
     */
    private String partnum;
    /**
     * 计术员
     */
    private String rounter;
    /**
     * 零件图号
     */
    private String  arcodice;
    /**
     *零件编码
     */
    private String arudm;
    /**
     *零部件名称
     */
    private String ardesart;

    /**
     * 物料属性
     */
    private String ctcodice;
    /**
     * BOM路径
     */
    private String bomurl;
    /**
     * 成本对象编码
     */
    private String objectcode;
    /**
     * 数量
     */
    private double qty;
    /**
     * 重量（净重）
     */
    private double weights;
    /**
     * 计划开始时间
     */
    private Date scdtinprv;
    /**
     * 计划结束时间
     */
    private Date scdtcons;
    /**
     * 生产批次编号
     */
    private String lotno;
    /**
     * 船检钢印标识
     */
    private String boatcheck;
    /**
     * 主承制部门
     */
    private String deptname;
    /**
     * 装配工艺版本号
     */
    private String ciclicodice;
    /**
     * APS排产优先级
     */
    private String yxj;
    /**
     * BOM序号
     */
    private String bomorder;
    /**
     * 炉批号
     */
    private String batchno;
    /**
     * 关重属性
     */
    private String arweight;
    /**
     * BOM编码
     */
    private String bomnum;
    /**
     * 工艺路线编码
     */
    private String lanum;
    /**
     * 备注
     */
    private String remarks;
    /**
     *数据来源
     */
    private String sourcetype;
    /**
     * 前单编号
     */
    private String orgnum;

    /**
     * 生产订单状态
     */
    private String status;

    /**
     * 停工标识
     */
    private String tgflag;
    /**
     * 工号代用
     */
    private String dyinfo;

    /**
     * 创建时间
     */
    private Date createtime;
}
