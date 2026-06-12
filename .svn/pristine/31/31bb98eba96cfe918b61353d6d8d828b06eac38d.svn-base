package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.Workshop;
import com.example.demo.basic.mapper.WorkshopMapper;
import com.example.demo.basic.model.WorkshopNoAndNameModel;
import com.example.demo.basic.service.WorkshopService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class WorkshopServiceImpl extends BaseServiceImpl<WorkshopMapper, Workshop> implements WorkshopService {
    @Override
    public List<Map<String, Object>> SelectRealWorkShopList() {
        return baseMapper.SelectRealWorkShopList();
    }

    //  车间信息列表
    public IPage<Workshop> queryWorkshopList(IPage<?> page, String search) {
        return baseMapper.queryWorkshopList(page, search);
    }


    // 车间编码名称，用于二级界面下拉框
    public List<WorkshopNoAndNameModel> queryWorkshopIdAndName() {
        return baseMapper.queryWorkshopNoAndName();
    }
}