package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.poi.hpsf.Decimal;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("APS_CLOCKING_BLOCK")
public class ClockingBlock implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ID_WORKER_STR)
    private String id;
	/**
	 * 模板ID
	 */
    private String shiftTemplateId;
	/**
	 * 索引序列顺序
	 */
    private Integer rowIndex;

	/**
	 * 开始位置
	 */
	private Integer startIndex;
	/**
	 * 结束位置
	 */
	private Integer endIndex;
	/**
	 * 开始时刻
	 */
	private String startTime;
	/**
	 * 结束时刻
	 */
	private String endTime;
	/**
	 * 时间区间
	 */
	private String during;
	/**
	 * 空闲 0 or工作 1
	 */
	private Integer states;
}
