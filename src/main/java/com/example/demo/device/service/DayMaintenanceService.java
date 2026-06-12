package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.DayMaintenance;
import com.example.demo.device.model.DayMaintenanceModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface DayMaintenanceService extends IBaseService<DayMaintenance> {

    IPage<DayMaintenanceModel> queryDayMaintenanceList(Page<DayMaintenanceModel> page, String gdzcbh, String search);

}