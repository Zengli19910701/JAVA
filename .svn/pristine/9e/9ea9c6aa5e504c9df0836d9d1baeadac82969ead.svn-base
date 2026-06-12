package com.example.demo.afterservice.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import javax.persistence.Id;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

//服务类型(军增、民增、民保、民调、军调、其它)
@Data
@TableName("spring_afterservice.t_servicetype")
public class ServiceType {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "servicetype_id")
	private Long servicetypeId;				//服务类型ID
	private String serviceTypeNum;			//服务类型编号
	private String serviceTypeName;			//服务类型名称
	private String remark;					//备注
}
