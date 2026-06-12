package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasDeviceType;
import com.example.demo.basic.model.BasDeviceTypeModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasDeviceTypeService extends IBaseService<BasDeviceType> {
    //  设备分类信息列表
    IPage<BasDeviceTypeModel> queryDeviceTypeList(Page<BasDeviceTypeModel> page,String search);
}
