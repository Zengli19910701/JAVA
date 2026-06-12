package com.example.demo.aps.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;
import java.util.Map;


/**
 * @Description: aps_ability
 * @Author: jeecg-boot
 * @Date:   2020-03-06
 * @Version: V1.0
 */
@Data
public class ApsShiftTemplateModel {

	private String id;

	private String shiftTemplateNo;
	/**名称*/

	private String shiftTemplateName;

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
	@JsonFormat(pattern="yyyy-MM-dd")
	private Date createTime;

	private String states;

	/**
	 * 备注
	 */
	private String remark;

	/**
	 * 类型 '日','周'
	 */
	private Integer templateType;
	/**
	 * 优先级
	 */
	private Integer priority;

	/**
	 * 描述
	 */
	private String describe;


}
