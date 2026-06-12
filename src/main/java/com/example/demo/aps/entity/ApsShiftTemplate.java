package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("APS_SHIFT_TEMPLATE")
public class ApsShiftTemplate implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ID_WORKER_STR)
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
