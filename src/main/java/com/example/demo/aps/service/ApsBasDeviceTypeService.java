package com.example.demo.aps.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsBasDeviceType;
import com.example.demo.aps.model.ApsBasDeviceTypeModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ApsBasDeviceTypeService extends IBaseService<ApsBasDeviceType> {
    //  设备分类信息列表
    IPage<ApsBasDeviceTypeModel> queryDeviceTypeList(Page<ApsBasDeviceTypeModel> page, String search);
}
