package com.example.demo.production.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.model.ErpOrderModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ErpOrderService extends IBaseService<ErpOrder> {
    //ERP_ORDER 的列表
    IPage<ErpOrderModel> queryErpOrderList(Page<ErpOrderModel> page,List<String> idList,String search);

    boolean addErpOrder(JSONObject jsonObject);

    //订单下发操作
    boolean orderCarryOut(String erpOrderId);

    ErpOrderModel findErpOrderInfo(String id);

}