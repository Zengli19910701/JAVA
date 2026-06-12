package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ProOrder;
import com.example.demo.production.model.ProOrderModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ProOrderService extends IBaseService<ProOrder> {
    //  生产订单列表
    IPage<ProOrderModel> queryProOrderList(Page<ProOrderModel> page,String search);

    //  生产订单列表:RigheCommessa+FCommesse
    IPage<ProOrderModel> queryProOrderListAll(Page<ProOrderModel> page,String search);
    List<ProOrderModel> queryProOrderListgetById(String id);


}
