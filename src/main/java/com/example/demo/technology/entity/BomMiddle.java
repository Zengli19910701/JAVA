package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.util.Date;


@Data
@TableName("T_BOM_BOMMIDDLE")
public class BomMiddle {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String fid;
        /**
         * 上级单据
         */
        private String fparentid;
        /**
         * 是否叶子节点
         */
        private Integer fisleaf;
        /**
         * 级次
         */
        private Integer flevel;
        /**
         * 长编码
         */
        private String flongnumber;
        /**
         * 名称
         */
        private String fname;
        /**
         * 单据编号
         */
        private String fnumber;
        /**
         * 最后修改者
         */
        private String flastupdateuserid;
        /**
         * 最后修改时间
         */
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date flastupdatetime;
        /**
         * 控制单元
         */
        private String fcontrolunitid;
        /**
         * 审核人
         */
        private String fauditorid;
        /**
         * 审核日期
         */
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date fauditortime;
        /**
         * 物料
         */
        private String fmaterialid;
        /**
         * 物料组
         */
        private String fmaterialgroupid;
        /**
         * 库存组织
         */
        private String fstorageorgunitid;
        /**
         * PDM使用组织
         */
        private String fpdmstoreage;
        /**
         * 项目
         */
        private String fprojectid;
        /**
         * PDM项目编码
         */
        private String fpdmproject;
        /**
         * 主制部门
         */
        private String fdutydepartmentid;
        /**
         * 规格型号
         */
        private String fmodel;
        /**
         * 计量单位
         */
        private String funitid;
        /**
         * 材料牌号
         */
        private String fmaterialmarkid;
        /**
         * 工程图号
         */
        private String fpicturenumber;
        /**
         * 消耗定额
         */
        private BigDecimal fconsumefixqty;
        /**
         * 设备台数
         */
        private BigDecimal fdeviceqty;
        /**
         * 材料标准
         */
        private String fmaterialstandard;
        /**
         * 材料标准
         */
        private String ftechnician;
        /**
         * 工艺单价
         */
        private BigDecimal ftechprice;
        /**
         * 毛重
         */
        private BigDecimal fgrossweight;
        /**
         * 净重
         */
        private BigDecimal fnetweight;
        /**
         * 面积
         */
        private BigDecimal farea;
        /**
         * 厚度
         */
        private BigDecimal fheight;
        /**
         * 下料件数
         */
        private BigDecimal fblkqty;
        /**
         * 下料尺寸
         */
        private String fblksize;
        /**
         * 采购标准
         */
        private String fpurstandard;
        /**
         * BOM序号
         */
        private String fbomseq;
        /**
         * 物料属性
         */
        private Integer fmaterialattribute;
        /**
         * 计划类型
         */
        private Integer fplanningmode;
        /**
         * bom类型
         */
        private Integer fbomtype;
        /**
         * 是否下料件
         */
        private Integer fisofmaterials;
        /**
         * 是否外包件
         */
        private Integer fisoutsourcing;
        /**
         * 客供件类型
         */
        private Integer fcustomersupplytype;
        /**
         * BOM路径
         */
        private String fbompath;
        /**
         * 父项BOM路径
         */
        private String fpdmupbompath;
        /**
         * 工艺路线
         */
        private String frooting;
        /**
         * 数据来源
         */
        private Integer fsourcetype;
        /**
         * 检验类型
         */
        private Integer fqualitytype;
        /**
         * PDM物料编码
         */
        private String fpdmmaterial;
        /**
         * 状态
         */
        private String fbasestatus;
        /**
         * 重复码
         */
        private Integer fduplicatenum;
        /**
         * PDM主制部门编码
         */
        private String fpdmdutydepartment;
        /**
         * 版本号
         */
        private Integer fversion;
        /**
         * 零部件名称
         */
        private String flbjname;
        /**
         * 零部件图号
         */
        private String flbjpicturenum;
        /**
         * 是否结构件外包
         */
        private Integer fisoutstructure;
        /**
         * PDM技术专业
         */
        private String fpdmprotech;
        /**
         * 是否带料外包
         */
        private Integer fisoutattmaterial;
        /**
         * 是否预提
         */
        private Integer fisprovision;
        /**
         * 是否厂外供料
         */
        private Integer fisoutsupply;
        /**
         * 技术专业
         */
        private String fprotechnologyid;
        /**
         * 是否预处理
         */
        private Integer fispreproccess;
        /**
         * 定价零部件名称
         */
        private String cfppname;
        /**
         * 定价零部件路径
         */
        private String cfppbompath;
        /**
         * 二级部套编码
         */
        private String cfsecondnumid;
        /**
         * 二级部套名称
         */
        private String cfsecondname;
        /**
         * 转出
         */
        private Integer cfrollout;
        /**
         * 是否打印
         */
        private Integer cfisprint;
        /**
         * 已生成协作申请
         */
        private Integer cfiscreatecollrequest;
        /**
         * 定价零部件编码
         */
        private String cfppnumber;
        /**
         * 转用
         */
        private Integer cfswitchs;
        /**
         * 出库检验
         */
        private String cfoutcheck;
        /**
         * 试验委托
         */
        private Integer cftestcommissioning;
        /**
         * 船检钢印标识
         */
        private String cfshipinspection;
        /**
         * 零件工艺版本
         */
        private String cfpartprocessversion;
        /**
         * PDMID
         */
        private String cfpdmid;
        /**
         * 工装所属零部件
         */
        private String cfgzsslbj;
        /**
         * 最后修改人
         */
        private String flastupdateuser;
        /**
         * 操作人信息
         */
        private String fapprove;
}

