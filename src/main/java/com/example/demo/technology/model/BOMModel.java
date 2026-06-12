package com.example.demo.technology.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class BOMModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 存货ID
         */
        private String inventoryId;
        /**
         * 父ID
         */
        private String parentId;
        /**
         * 排序号
         */
        private String sequence;
        /**
         * 隐藏标识
         */
        private String hideFlag;
        /**
         * 备注
         */
        private String remark;
        /**
         * 数量（用量）
         */
        private Float num;
        /**
         * 系列（标记同一个BOM的节点）
         */
        private String tecVersionId;
        //存货编号
        private String inventoryNo;
        //存货名称
        private String inventoryName;
        //计量单位
        private String mainUnit;
        //存货规格
        private String specifications;
        //是否自制
        private Integer isSelfMade;
        //父节点存货编码
        private String parentInventoryNo;
        //父节点存货名称
        private String parentInventoryName;
        //父节点编码+名称
        private String parentName;
        /**材料牌号**/
        private String clph;
        /**零件图号**/
        private String ljth;
        /**BOM序号**/
        private String bomOrder;
        /**子项编号**/
        private String arfiglio;
        /**需求量**/
        private Float dbqtanec;
        /**基数**/
        private Float dbjnum;
        /**领料单状态/1/未生成，2/生成领料单，3/已领料，4/已审批，6/退料**/
        private String pickupstatus;
        /**ERP库房**/
        private String erpwar;
        /**领料单号**/
        private String pickingno;
        /**是否非通用件/0/非通用件，1/通用件**/
        private String isgeneral;
        /**同批标示**/
        private String tempid;
        /**实际物料**/
        private String factarcodice;
        /**转运人**/
        private String moveman;
        /**配送时间**/
        private Date movetime;
        /**标示/0/默认BOM数据，1/新增的数据**/
        private String isflag;
        /**BOM编码**/
        private String bomcode;
        /**是否虚拟库物料/0/否，1/是**/
        private String isvirtual;
        /**下料尺寸**/
        private String materialsize;
        /**下料件数**/
        private String materialqty;
        /**返修人**/
        private String createuser;
        /**返修时间**/
        private Date createtime;
        /**领料部门编码**/
        private String applydeptment;
        /**物料来源/0/正常，5/返修，10/报废，15/临时工艺，20/丢失补料**/
        private String bttype;
        /**是否已发送ERP/0/默认，1/供应，2/发送ERP**/
        private String isrepair;
        /**是否已物料准备完毕/0/未完成，1/已完成**/
        private String isready;
        /**是否检验项/0/否，1/是**/
        private String ischeck;
        /**计量单位**/
        private String arudm;
        /**备注**/
        private String entrynote;
        /**是否代用/0/否，1/是**/
        private String isswitch;
        /**是否外包件/0/否，1/是**/
        private String iswbj;
        /**是否客供件/0/否，1/是**/
        private String iskgj;
}

