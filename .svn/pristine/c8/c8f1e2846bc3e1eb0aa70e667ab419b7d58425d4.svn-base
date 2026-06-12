package com.example.demo.afterservice.model;


//计划状态
public enum PlanStatusModel {
	UNEXECUTED("未执行"),EXECUTED("执行中"),Completed("已完成");
	
	private String name;

	private PlanStatusModel(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	//通过名称获取枚举值
	public static PlanStatusModel fromName(String name) {
		for(PlanStatusModel planStatus: PlanStatusModel.values()) {
			if(planStatus.getName().equals(name)) {
				return planStatus;
			}
		}
		return null;
	}
	
}
