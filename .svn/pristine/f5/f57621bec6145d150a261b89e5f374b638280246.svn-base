package com.example.demo.erp.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.erp.entity.PlannerOrder;
import com.example.demo.erp.model.PlannerOrderModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface PlannerOrderService extends IBaseService<PlannerOrder> {
    //ERP计划订单信息
    IPage<PlannerOrderModel> queryPlannerOrderList(Page<PlannerOrderModel> page, String search);
}
