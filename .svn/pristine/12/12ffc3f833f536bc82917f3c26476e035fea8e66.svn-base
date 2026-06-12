package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.Repair;
import com.example.demo.device.mapper.RepairMapper;
import com.example.demo.device.model.RepairModel;
import com.example.demo.device.service.RepairService;
import org.springframework.stereotype.Service;

@Service
public class RepairServiceImpl extends BaseServiceImpl<RepairMapper, Repair> implements RepairService {
    //  维修信息列表
    public IPage<RepairModel> queryRepairList(Page<RepairModel> page, String deviceId, String search) {
        return baseMapper.queryRepairList(page, deviceId, search);
    }
}