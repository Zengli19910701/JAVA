package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.OneMaintenance;
import com.example.demo.device.mapper.OneMaintenanceMapper;
import com.example.demo.device.model.OneMaintenanceModel;
import com.example.demo.device.service.OneMaintenanceService;
import org.springframework.stereotype.Service;

@Service
public class OneMaintenanceServiceImpl extends BaseServiceImpl<OneMaintenanceMapper, OneMaintenance> implements OneMaintenanceService {


    public IPage<OneMaintenanceModel> queryOneMaintenanceList(Page<OneMaintenanceModel> page, String gdzcbh, String search) {
        return baseMapper.queryOneMaintenanceList(page, gdzcbh, search);
    }

}