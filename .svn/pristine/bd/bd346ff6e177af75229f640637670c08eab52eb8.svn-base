package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.OneMaintenance;
import com.example.demo.device.entity.TwoMaintenance;
import com.example.demo.device.mapper.OneMaintenanceMapper;
import com.example.demo.device.mapper.TwoMaintenanceMapper;
import com.example.demo.device.model.OneMaintenanceModel;
import com.example.demo.device.model.TwoMaintenanceModel;
import com.example.demo.device.service.OneMaintenanceService;
import com.example.demo.device.service.TwoMaintenanceService;
import org.springframework.stereotype.Service;

@Service
public class TwoMaintenanceServiceImpl extends BaseServiceImpl<TwoMaintenanceMapper, TwoMaintenance> implements TwoMaintenanceService {


    public IPage<TwoMaintenanceModel> queryTwoMaintenanceList(Page<TwoMaintenanceModel> page, String gdzcbh, String search) {
        return baseMapper.queryTwoMaintenanceList(page, gdzcbh, search);
    }

}