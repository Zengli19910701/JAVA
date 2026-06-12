package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.entity.ApsBasDevice;
import com.example.demo.aps.mapper.ApsBasDeviceMapper;
import com.example.demo.aps.model.ApsBasDeviceModel;
import com.example.demo.aps.service.ApsBasDeviceService;
import org.springframework.stereotype.Service;

@Service
public class ApsBasDeviceServiceImpl extends BaseServiceImpl<ApsBasDeviceMapper, ApsBasDevice> implements ApsBasDeviceService {
    //  设备信息列表
    public IPage<ApsBasDeviceModel> queryDeviceList(Page<ApsBasDeviceModel> page, String search){
        return baseMapper.queryDeviceList(page,search);
    }
}
