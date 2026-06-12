package com.example.demo.production.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ProOrder;
import com.example.demo.production.mapper.ProOrderMapper;
import com.example.demo.production.model.ProOrderModel;
import com.example.demo.production.service.ProOrderService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class ProOrderServiceImpl  extends BaseServiceImpl<ProOrderMapper, ProOrder> implements ProOrderService {

    //  生产订单信息列表
    public IPage<ProOrderModel> queryProOrderList(Page<ProOrderModel> page, String search){
        return baseMapper.queryProOrderList(page, search);
    }

    //  生产订单列表:RigheCommessa+FCommesse
    public IPage<ProOrderModel> queryProOrderListAll(Page<ProOrderModel> page, String search){
        return baseMapper.queryProOrderListAll(page, search);
    }
    public List<ProOrderModel> queryProOrderListgetById(String id) {
        return baseMapper.queryProOrderListgetById(id);
    }

}
