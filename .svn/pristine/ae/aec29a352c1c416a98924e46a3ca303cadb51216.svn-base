package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;

import com.example.demo.basic.entity.BasWcDevice;
import com.example.demo.basic.mapper.BasWcDeviceMapper;
import com.example.demo.basic.model.BasWcDeviceModel;
import com.example.demo.basic.service.BasWcDeviceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BasWcDeviceServiceImpl extends BaseServiceImpl<BasWcDeviceMapper, BasWcDevice> implements BasWcDeviceService {
    //工作中心与设备信息列表
    public IPage<BasWcDeviceModel> queryWcDeviceList(Page<BasWcDeviceModel> page, String search)
    {
        return baseMapper.queryWcDeviceList(page, search);
    }
    //  通过id查找工作中心与设备信息
    public List<BasWcDeviceModel> queryWcDeviceByid(String id) {
        return baseMapper.queryWcDeviceByid(id);
    }

    @Override
    public List<BasWcDeviceModel> getDevsByWCNO(Page<BasWcDeviceModel> page, String wcno) {
        return baseMapper.getDevsByWCNO(page,wcno);
    }
}
