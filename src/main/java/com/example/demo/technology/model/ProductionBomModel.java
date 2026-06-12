package com.example.demo.technology.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description: BIZ_SC_PRODUCTION_BOM
 * @Author: jeecg-boot
 * @Date:   2020-02-24
 * @Version: V1.0
 */
@Data
@TableName("biz_sc_production_bom")
public class ProductionBomModel implements Serializable {
	private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ID_WORKER_STR)
	private String id;
	/**存货档案id*/
	private String inventoryId;
	/**父节点id*/
	private String parentid;
	/**是否根节点*/
	private String isroot;
	/**订单id*/
	private String orderId;
	/**是否自制*/
	private String attributeFlag;
	/**数量*/
	private String num;
	/**自制件长度*/
	private String length;
	/**自制件宽度*/
	private String width;
	/**自制件高度*/
	private String height;
	/**自制件密度*/
	private String density;
	/**自制件重量*/
	private String weight;
	/**删除标识1为已删除*/
	private String hideflag;
	/**操作人编号，系统当前登录人员*/
	private String operatorno;
	/**操作时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date operatetime;
	/**基本用量*/
	private String dosage;
	/**总用量*/
	private String tDosage;
	/**排产标识1为进行排产*/
	private String scheflag;
	/**allweight*/
	private String allweight;

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String category;

	/**seq*/
	private Integer seq;
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date startTime;

	private String combin;
	private String bCode;
	private String bName;
	private String bPicture;
	private String bType;
	private String dCategoryName;
	private String battributeFlag;
	private String bUnit;
	private String bMainUnit;
	private String bAuxUnit;
	private String bRate;



	public static long getSerialVersionUID() {
		return serialVersionUID;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(String inventoryId) {
		this.inventoryId = inventoryId;
	}

	public String getParentid() {
		return parentid;
	}

	public void setParentid(String parentid) {
		this.parentid = parentid;
	}

	public String getIsroot() {
		return isroot;
	}

	public void setIsroot(String isroot) {
		this.isroot = isroot;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getattributeFlag() {
		return attributeFlag;
	}

	public void setattributeFlag(String attributeFlag) {
		this.attributeFlag = attributeFlag;
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public String getLength() {
		return length;
	}

	public void setLength(String length) {
		this.length = length;
	}

	public String getWidth() {
		return width;
	}

	public void setWidth(String width) {
		this.width = width;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getDensity() {
		return density;
	}

	public void setDensity(String density) {
		this.density = density;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getHideflag() {
		return hideflag;
	}

	public void setHideflag(String hideflag) {
		this.hideflag = hideflag;
	}

	public String getOperatorno() {
		return operatorno;
	}

	public void setOperatorno(String operatorno) {
		this.operatorno = operatorno;
	}

	public Date getOperatetime() {
		return operatetime;
	}

	public void setOperatetime(Date operatetime) {
		this.operatetime = operatetime;
	}

	public String getDosage() {
		return dosage;
	}

	public void setDosage(String dosage) {
		this.dosage = dosage;
	}

	public String gettDosage() {
		return tDosage;
	}

	public void settDosage(String tDosage) {
		this.tDosage = tDosage;
	}

	public String getScheflag() {
		return scheflag;
	}

	public void setScheflag(String scheflag) {
		this.scheflag = scheflag;
	}

	public String getAllweight() {
		return allweight;
	}

	public void setAllweight(String allweight) {
		this.allweight = allweight;
	}

	public Integer getSeq() {
		return seq;
	}

	public void setSeq(Integer seq) {
		this.seq = seq;
	}

	public String getCombin() {
		return combin;
	}

	public void setCombin(String combin) {
		this.combin = combin;
	}

	public String getbCode() {
		return bCode;
	}

	public void setbCode(String bCode) {
		this.bCode = bCode;
	}

	public String getbName() {
		return bName;
	}

	public void setbName(String bName) {
		this.bName = bName;
	}

	public String getbPicture() {
		return bPicture;
	}

	public void setbPicture(String bPicture) {
		this.bPicture = bPicture;
	}

	public String getbType() {
		return bType;
	}

	public void setbType(String bType) {
		this.bType = bType;
	}

	public String getdCategoryName() {
		return dCategoryName;
	}

	public void setdCategoryName(String dCategoryName) {
		this.dCategoryName = dCategoryName;
	}

	public String getbattributeFlag() {
		return battributeFlag;
	}

	public void setbattributeFlag(String battributeFlag) {
		this.battributeFlag = battributeFlag;
	}

	public String getbUnit() {
		return bUnit;
	}

	public void setbUnit(String bUnit) {
		this.bUnit = bUnit;
	}

	public String getbMainUnit() {
		return bMainUnit;
	}

	public void setbMainUnit(String bMainUnit) {
		this.bMainUnit = bMainUnit;
	}

	public String getbAuxUnit() {
		return bAuxUnit;
	}

	public void setbAuxUnit(String bAuxUnit) {
		this.bAuxUnit = bAuxUnit;
	}

	public String getbRate() {
		return bRate;
	}

	public void setbRate(String bRate) {
		this.bRate = bRate;
	}
}
