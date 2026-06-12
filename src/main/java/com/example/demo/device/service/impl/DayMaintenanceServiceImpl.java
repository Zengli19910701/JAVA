package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.DayMaintenance;
import com.example.demo.device.mapper.DayMaintenanceMapper;
import com.example.demo.device.model.DayMaintenanceModel;
import com.example.demo.device.service.DayMaintenanceService;
import org.springframework.stereotype.Service;

@Service
public class DayMaintenanceServiceImpl extends BaseServiceImpl<DayMaintenanceMapper, DayMaintenance> implements DayMaintenanceService {


    public IPage<DayMaintenanceModel> queryDayMaintenanceList(Page<DayMaintenanceModel> page, String gdzcbh, String search) {
        return baseMapper.queryDayMaintenanceList(page, gdzcbh, search);
    }

}