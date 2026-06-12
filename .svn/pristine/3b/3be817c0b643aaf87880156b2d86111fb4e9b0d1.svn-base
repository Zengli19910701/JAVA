package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasDevice;
import com.example.demo.basic.model.BasDeviceModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasDeviceService  extends IBaseService<BasDevice>{
    //  设备信息列表
    IPage<BasDeviceModel> queryDeviceList(Page<BasDeviceModel> page,String search);

    //根据设备编号获取设备信息
    BasDeviceModel getDevinfoByNum(String num);
}
