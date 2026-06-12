package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.Maintain;
import com.example.demo.device.mapper.MaintainMapper;
import com.example.demo.device.model.MaintainModel;
import com.example.demo.device.service.MaintainService;
import org.springframework.stereotype.Service;

@Service
public class MaintainServiceImpl extends BaseServiceImpl<MaintainMapper, Maintain> implements MaintainService {

    //  巡检信息列表
    public IPage<MaintainModel> queryMaintainList(Page<MaintainModel> page, String deviceId, String search) {
        return baseMapper.queryMaintainList(page, deviceId, search);
    }
}