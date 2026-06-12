package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.PlanMotor;
import com.example.demo.production.model.planMotorModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface PlanMotorService extends IBaseService<PlanMotor> {

    IPage<planMotorModel> getPlanMotorList(Page<planMotorModel> page, String search);

}