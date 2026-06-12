package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.WeekMaintenance;
import com.example.demo.device.model.WeekMaintenanceModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WeekMaintenanceService extends IBaseService<WeekMaintenance> {

    IPage<WeekMaintenanceModel> queryWeekMaintenanceList(Page<WeekMaintenanceModel> page, String gdzcbh, String search);

}