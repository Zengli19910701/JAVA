package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasDevice;
import com.example.demo.basic.mapper.BasDeviceMapper;
import com.example.demo.basic.model.BasDeviceModel;
import com.example.demo.basic.service.BasDeviceService;
import org.springframework.stereotype.Service;

@Service
public class BasDeviceServiceImpl extends BaseServiceImpl<BasDeviceMapper, BasDevice> implements BasDeviceService {
    //  设备信息列表
    public IPage<BasDeviceModel> queryDeviceList(Page<BasDeviceModel> page, String search){
        return baseMapper.queryDeviceList(page,search);
    }

    @Override
    public BasDeviceModel getDevinfoByNum(String num) {
        return baseMapper.getDevinfoByNum(num);
    }
}
