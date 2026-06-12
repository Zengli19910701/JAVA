package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csicit.ace.bpm.BpmManager;
import com.example.demo.station.entity.WipPurchase;
import com.example.demo.station.mapper.WipPurchaseMapper;
import com.example.demo.station.service.IWipPurchaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class WipPurchaseServiceImpl extends ServiceImpl<WipPurchaseMapper,WipPurchase> implements IWipPurchaseService {
    @Autowired
    private WipPurchaseMapper wipPurchaseMapper;

    @Autowired
    BpmManager bpmManager;


    @Override
    public Page<WipPurchase> getWipPurchases(Page<WipPurchase> page, String userId) {
        return wipPurchaseMapper.getWipPurchases(page,userId);
    }

    @Override
    public boolean addWipPurchase(WipPurchase wipPurchase) {
        if(!save(wipPurchase)){
            return false;
        }
        // 创建流程实例
        bpmManager.createFlowInstanceByCode(wipPurchase.getFlowCode(),wipPurchase.getId());
        return true;
    }

    @Override
    public WipPurchase getDetail(String id){
        return wipPurchaseMapper.getDetail(id);
    }
}
