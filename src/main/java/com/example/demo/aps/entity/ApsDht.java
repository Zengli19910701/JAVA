package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description: APS_DHT
 * @Author: YANGKAIYUE
 * @Date:   2020-09-28
 * @Version: V1.0
 */
@Data
@TableName("aps_dht")
public class ApsDht implements Serializable {
    private static final long serialVersionUID = 1L;

	/**paichangflag*/

	private String paichangflag;



    private String paiccomment;
	/**states*/

    private String states;
	/**id*/
	@TableId(type = IdType.ID_WORKER_STR)
    private String id;
	/**订单ID*/

    private String orderid;
	/**订单编号*/

    private String orderno;
	/**工序名称*/

    private String processname;
	/**bomID*/

    private String bomid;

    private String name;
	/**车间id*/

    private String workshopid;
	/**车间名称*/

    private String workshopname;
	/**设备id*/

    private String workequipmentname;
	/**设备名称*/

    private String workequipmentid;
	/**班组id*/

    private String workteamid;
	/**班组名称*/

    private String workteamname;
	/**开始时间*/

	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date startDate;
	/**结束时间*/

	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date endDate;
	/**持续时间*/

    private String duration;
	/**父节点id*/

    private String parent;
	/** progress */

	private String progress;
	/**截止日期*/

	private Date deadline;
}
