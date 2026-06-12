package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import javax.persistence.Id;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("HIS_PRODPLAN")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HisProdplan {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 顺序代码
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime codtconfprv;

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
     * 技术员
     */
    private String rounter;

    /**
     * 零件图号
     */
    private String arcodice;

    /**
     * 零件编码
     */
    private String arudm;

    /**
     * 零件名称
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
     * 订单数量
     */
    private Integer qty;

    /**
     * 重量（净重）
     */
    private Double weights;

    /**
     * 计划开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date scdtinprv;

    /**
     * 计划结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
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
     * 订单优先级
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
     * 数据来源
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
     * 版本号
     */
    private Integer version;

    /**
     * 变更单号
     */
    private String changenumber;

    /**
     * 修改类型
     */
    private String edittype;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /**
     * 更新人
     */
    private String updatedBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;

    /**
     * 节点ID（旧）
     */
    private String oldsnodeid;

    /**
     * 二级部套编码(旧)
     */
    private String oldpartnum;

    /**
     * 技术员(旧)
     */
    private String oldrounter;

    /**
     * 零件图号（旧）
     */
    private String oldarcodice;

    /**
     * 零件编码（旧）
     */
    private String oldarudm;

    /**
     * 零件名称（旧）
     */
    private String oldardesart;

    /**
     * 物料属性（旧）
     */
    private String oldctcodice;

    /**
     * BOM路径（旧）
     */
    private String oldbomurl;

    /**
     * 成本对象编码（旧）
     */
    private String oldobjectcode;

    /**
     * 订单数量（旧）
     */
    private Integer oldqty;

    /**
     * 计划开始日期（旧）
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date oldscdtinprv;

    /**
     * 计划结束日期（旧）
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date oldscdtcons;

    /**
     * 生产批次编号（旧）
     */
    private String oldlotno;

    /**
     * 船检钢印标识（旧）
     */
    private String oldboatcheck;

    /**
     * 主承制部门（旧）
     */
    private String olddeptname;

    /**
     * 装配工艺版本号（旧）
     */
    private String oldciclicodice;

    /**
     * BOM序号（旧）
     */
    private String oldbomorder;

    /**
     * 炉批号（旧）
     */
    private String oldbatchno;

    /**
     * 关重属性（旧）
     */
    private String oldarweight;

}