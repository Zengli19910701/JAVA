package com.example.demo.aps.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @Description: aps_ability
 * @Author: jeecg-boot
 * @Date:   2020-03-06
 * @Version: V1.0
 */
@Data
public class ApsDhtModel {

//	/**id*/
//	@TableId(type = IdType.ID_WORKER_STR)
//	private String id;
	/**
	 * 能力编号
	 */

	private String text;
	/**
	 * 能力名称
	 */

	private String id;


	private String inventoryId;
	/**
	 * 备注
	 */

	private String parent;

	public String tecVersionId;

	public String orderNo;

	@JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date startDate;
	/**
	 * 结束时间
	 */

	@JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date endDate;

	private String start_date;
	/**
	 * 结束时间
	 */


	private String end_date;

	public List<Map> owner;
	public String type;
	public String orderId;


}
