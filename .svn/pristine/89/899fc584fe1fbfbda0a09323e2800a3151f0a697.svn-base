package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.TwoprecMaintenance;
import com.example.demo.device.mapper.TwoprecMaintenanceMapper;
import com.example.demo.device.model.TwoprecMaintenanceModel;
import com.example.demo.device.service.TwoprecMaintenanceService;
import org.springframework.stereotype.Service;

@Service
public class TwoprecMaintenanceServiceImpl extends BaseServiceImpl<TwoprecMaintenanceMapper, TwoprecMaintenance> implements TwoprecMaintenanceService {


    public IPage<TwoprecMaintenanceModel> queryTwoprecMaintenanceList(Page<TwoprecMaintenanceModel> page, String gdzcbh, String search) {
        return baseMapper.queryTwoprecMaintenanceList(page, gdzcbh, search);
    }

}