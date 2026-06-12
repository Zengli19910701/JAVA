package com.example.demo.aps.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.entity.ApsBasWcDevice;
import com.example.demo.aps.mapper.ApsBasWcDeviceMapper;
import com.example.demo.aps.model.ApsBasDeviceModel;
import com.example.demo.aps.model.ApsBasWcDeviceModel;
import com.example.demo.aps.service.ApsBasWcDeviceService;
import org.springframework.stereotype.Service;

import java.util.List;

//@DS("slave1")
@Service

public class ApsBasWcDeviceServiceImpl extends BaseServiceImpl<ApsBasWcDeviceMapper, ApsBasWcDevice> implements ApsBasWcDeviceService {
    //工作中心与设备列表
    public IPage<ApsBasWcDeviceModel> queryBasWorkcendevList(Page<ApsBasWcDeviceModel> page, String search) {
        return baseMapper.queryBasWorkcendevList(page,search);
    }

    public IPage<ApsBasDeviceModel> queryBasWorkcendevStaffList(Page<ApsBasDeviceModel> page, String basTeamId, String search) {
        return baseMapper.queryBasWorkcendevStaffList(page, basTeamId, search);
    }
//    public List<ApsBasDeviceModel> queryBasWorkcendevByid(String id) {
//        return baseMapper.queryBasWorkcendevByid(id);
//    }
    public List<ApsBasWcDevice> queryCDFM(String id) {
        return baseMapper.queryCDFM(id);
    }

    public void insertCDFM(String cc,String ma)
    {
         baseMapper.insertCDFM(cc,ma);
    }

}
