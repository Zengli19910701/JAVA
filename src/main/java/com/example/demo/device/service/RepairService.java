package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.Repair;
import com.example.demo.device.model.RepairModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RepairService extends IBaseService<Repair> {
    //  维修信息列表
    IPage<RepairModel> queryRepairList(Page<RepairModel> page, String deviceId, String search);


}