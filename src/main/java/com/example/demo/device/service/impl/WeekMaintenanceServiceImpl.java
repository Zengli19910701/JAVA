package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.DayMaintenance;
import com.example.demo.device.entity.WeekMaintenance;
import com.example.demo.device.mapper.DayMaintenanceMapper;
import com.example.demo.device.mapper.WeekMaintenanceMapper;
import com.example.demo.device.model.DayMaintenanceModel;
import com.example.demo.device.model.WeekMaintenanceModel;
import com.example.demo.device.service.DayMaintenanceService;
import com.example.demo.device.service.WeekMaintenanceService;
import org.springframework.stereotype.Service;

@Service
public class WeekMaintenanceServiceImpl extends BaseServiceImpl<WeekMaintenanceMapper, WeekMaintenance> implements WeekMaintenanceService {


    public IPage<WeekMaintenanceModel> queryWeekMaintenanceList(Page<WeekMaintenanceModel> page, String gdzcbh, String search) {
        return baseMapper.queryWeekMaintenanceList(page, gdzcbh, search);
    }

}