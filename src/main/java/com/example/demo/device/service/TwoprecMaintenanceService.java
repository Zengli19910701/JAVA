package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.TwoprecMaintenance;
import com.example.demo.device.model.TwoprecMaintenanceModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface TwoprecMaintenanceService extends IBaseService<TwoprecMaintenance> {

    IPage<TwoprecMaintenanceModel> queryTwoprecMaintenanceList(Page<TwoprecMaintenanceModel> page, String gdzcbh, String search);

}