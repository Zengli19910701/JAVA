package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.OneMaintenance;
import com.example.demo.device.model.OneMaintenanceModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface OneMaintenanceService extends IBaseService<OneMaintenance> {

    IPage<OneMaintenanceModel> queryOneMaintenanceList(Page<OneMaintenanceModel> page, String gdzcbh, String search);

}