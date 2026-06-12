package com.example.demo.production.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.PlanOrder;
import com.example.demo.production.model.PlanOrderModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface PlanOrderService extends IBaseService<PlanOrder> {
    //WMES生产计划订单列表
    IPage<PlanOrderModel> getPlanOrderList(Page<PlanOrderModel> page, JSONObject search, String deptcode);

    //根据ID查询WMES生产计划订单详细信息
    PlanOrderModel getPlanOrderByID(String id);

    String getMaxSeq(String projectno);

    PlanOrderModel getTopPlanOrder(String projectno, String arcodice);
}
