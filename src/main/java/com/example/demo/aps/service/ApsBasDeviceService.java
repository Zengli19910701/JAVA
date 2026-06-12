package com.example.demo.aps.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsBasDevice;
import com.example.demo.aps.model.ApsBasDeviceModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ApsBasDeviceService extends IBaseService<ApsBasDevice>{
    //  设备信息列表
    IPage<ApsBasDeviceModel> queryDeviceList(Page<ApsBasDeviceModel> page, String search);
}
