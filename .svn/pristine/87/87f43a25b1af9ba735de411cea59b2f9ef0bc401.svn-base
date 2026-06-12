package com.example.demo.erp.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.erp.entity.PlannerOrder;
import com.example.demo.erp.mapper.PlannerOrderMapper;
import com.example.demo.erp.model.PlannerOrderModel;
import com.example.demo.erp.service.PlannerOrderService;
import org.springframework.stereotype.Service;

@Service
@DS("slave_2")
public class PlannerOrderServiceImpl extends BaseServiceImpl<PlannerOrderMapper, PlannerOrder> implements PlannerOrderService {
    @Override
    public IPage<PlannerOrderModel> queryPlannerOrderList(Page<PlannerOrderModel> page, String search) {
        return baseMapper.queryPlannerOrderList(page,search);
    }
}
