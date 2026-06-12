package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.PlanMotor;
import com.example.demo.production.mapper.PlanMotorMapper;
import com.example.demo.production.model.planMotorModel;
import com.example.demo.production.service.PlanMotorService;
import org.springframework.stereotype.Service;


@Service
public class PlanMotorServiceImpl extends BaseServiceImpl<PlanMotorMapper, PlanMotor> implements PlanMotorService {

    public IPage<planMotorModel> getPlanMotorList(Page<planMotorModel> page, String search) {
        return baseMapper.getPlanMotorList(page, search);
    }

}
