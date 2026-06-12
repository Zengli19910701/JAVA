package com.example.demo.outsource.service.impl;

import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.outsource.mapper.OutsourceMapper;
import com.example.demo.outsource.model.OutsourceInstorageModel;
import com.example.demo.outsource.model.OutsourceModel;
import com.example.demo.outsource.service.OutsourceService;
import com.example.demo.purchase.service.PurchaseListService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.technology.service.TecVersionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class OutsourceServiceImpl extends BaseServiceImpl<OutsourceMapper,BOM> implements OutsourceService {
    @Autowired
    BpmManager bpmManager;
    @Autowired
    TecVersionService tecVersionService;
    @Autowired
    OutsourceService outsourceService;



    public List<OutsourceModel> queryOutsource(String versionId){

        return baseMapper.queryOutsource(versionId);
    }
    public List<OutsourceInstorageModel> queryOutsourceInstorage(String orderNo){
        return baseMapper.queryOutsourceInstorage(orderNo);
    }
}
