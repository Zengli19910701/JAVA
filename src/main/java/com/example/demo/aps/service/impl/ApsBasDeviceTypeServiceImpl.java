package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.entity.ApsBasDeviceType;
import com.example.demo.aps.mapper.ApsBasDeviceTypeMapper;
import com.example.demo.aps.model.ApsBasDeviceTypeModel;
import com.example.demo.aps.service.ApsBasDeviceTypeService;
import org.springframework.stereotype.Service;

@Service
public class ApsBasDeviceTypeServiceImpl extends BaseServiceImpl<ApsBasDeviceTypeMapper, ApsBasDeviceType> implements ApsBasDeviceTypeService {
    //  设备分类信息列表
    public IPage<ApsBasDeviceTypeModel> queryDeviceTypeList(Page<ApsBasDeviceTypeModel> page, String search){
        return baseMapper.queryDeviceTypeList(page,search);
    }
}
