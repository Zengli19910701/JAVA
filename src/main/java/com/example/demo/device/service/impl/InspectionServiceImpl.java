package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.Inspection;
import com.example.demo.device.mapper.InspectionMapper;
import com.example.demo.device.model.InspectionModel;
import com.example.demo.device.service.InspectionService;
import org.springframework.stereotype.Service;

@Service
public class InspectionServiceImpl extends BaseServiceImpl<InspectionMapper, Inspection> implements InspectionService {
    //  工序信息列表
    public IPage<InspectionModel> queryInspectionList(Page<InspectionModel> page, String deviceId, String search){


        return baseMapper.queryInspectionList(page, deviceId, search);    }
}