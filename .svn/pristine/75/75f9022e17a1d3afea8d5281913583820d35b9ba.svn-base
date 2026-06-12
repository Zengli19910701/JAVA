package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("TEC_BOM")
public class BOM {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 存货ID,工号
         */
        private String inventoryid;
        /**
         * 父ID,派工单号
         */
        private String parentid;

        /**
         * laid
         */
        private String laid;

        /**
         * ERP条码
         */
        private String erpcode;
        /**
         * 物料编码
         */
        private String arudm;
        /**
         * 物料名称
         */
        private String ardesart;
        /**
         * 数量（用量）
         */
        private Float num;
        /**
         * 规格型号
         */
        private String tecversionid;
        /**
         * 材料牌号
         */
        private String clph;
        /**
         * 零件图号
         * **/
        private String ljth;
        /**
         * BOM序号
         */
        private String bomorder;
        /**
         * 子项编号
         */
        private String arfiglio;
        /**
         * 需求量
         */
        private Double dbqtanec;
        /**
         * 基数
         */
        private Double dbjnum;
        /**
         * 领料单状态/1/未生成，2/生成领料单，3/已领料，4/已审批，6/退料
         */
        private String pickupstatus;
        /**
         * ERP库房
         */
        private String erpwar;
        /**
         * 领料单号
         */
        private String pickingno;
        /**
         * 是否非通用件/0/非通用件，1/通用件
         */
        private String isgeneral;
        /**
         * 同批标示
         */
        private String tempid;
        /**
         * 实际物料
         */
        private String factarcodice;
        /**
         * 转运人
         */
        private String moveman;
        /**配送时间**/
        private Date movetime;
        /**
         * 标示/0/默认BOM数据，1/新增的数据
         */
        private String isflag;
        /**BOM编码**/
        private String bomcode;
        /**
         * 是否虚拟库物料/0/否，1/是
         */
        private String isvirtual;
        /**
         * 下料尺寸
         */
        private String materialsize;
        /**
         * 下料件数
         */
        private String materialqty;
        /**
         * 返修人
         */
        private String createuser;
        /**
         * 返修时间
         */
        private Date createtime;
        /**
         * 领料部门编码
         */
        private String applydeptment;
        /**
         * 物料来源/0/正常，5/返修，10/报废，15/临时工艺，20/丢失补料
         */
        private String bttype;
        /**
         *是否已发送ERP/0/默认，1/供应，2/发送ERP
         */
        private String isrepair;
        /**
         * 是否已物料准备完毕/0/未完成，1/已完成
         */
        private String isready;
        /**
         * 是否检验项/0/否，1/是
         */
        private String ischeck;
        /**
         * 计量单位
         */
        private String jldw;
        /**
         * 备注
         */
        private String entrynote;
        /**
         * 是否代用/0/否，1/是
         */
        private String isswitch;
        /**
         * 是否外包件/0/否，1/是
         */
        private String iswbj;
        /**
         * 是否客供件/0/否，1/是
         */
        private String iskgj;
}

