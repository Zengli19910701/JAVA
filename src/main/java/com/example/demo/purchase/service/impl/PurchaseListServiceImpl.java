package com.example.demo.purchase.service.impl;

import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.purchase.model.PurchaseInstorageModel;
import com.example.demo.purchase.model.PurchaseModel;
import com.example.demo.purchase.service.PurchaseListService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.purchase.mapper.PurchaseListMapper;
import com.example.demo.technology.service.TecVersionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PurchaseListServiceImpl extends BaseServiceImpl<PurchaseListMapper, BOM> implements PurchaseListService {

    @Autowired
    BpmManager bpmManager;
    @Autowired
    TecVersionService tecVersionService;
    @Autowired
    PurchaseListService purchaseListService;

    public List<PurchaseModel> queryPurchaseTreeList(String versionId) {
        return baseMapper.queryPurchaseTreeList(versionId);
    }


    public List<PurchaseInstorageModel> queryStInstorage(String orderNo){
        return baseMapper.queryStInstorage(orderNo);
    }

}