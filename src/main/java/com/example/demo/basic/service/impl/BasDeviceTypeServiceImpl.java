package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasDeviceType;
import com.example.demo.basic.mapper.BasDeviceTypeMapper;
import com.example.demo.basic.model.BasDeviceTypeModel;
import com.example.demo.basic.service.BasDeviceTypeService;
import org.springframework.stereotype.Service;

@Service
public class BasDeviceTypeServiceImpl extends BaseServiceImpl<BasDeviceTypeMapper, BasDeviceType> implements BasDeviceTypeService {
    //  设备分类信息列表
    public IPage<BasDeviceTypeModel> queryDeviceTypeList(Page<BasDeviceTypeModel> page, String search){
        return baseMapper.queryDeviceTypeList(page,search);
    }
}
