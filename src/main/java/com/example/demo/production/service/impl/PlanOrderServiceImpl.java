package com.example.demo.production.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.PlanOrder;
import com.example.demo.production.mapper.PlanOrderMapper;
import com.example.demo.production.model.PlanOrderModel;
import com.example.demo.production.service.PlanOrderService;
import org.springframework.stereotype.Service;

@Service
public class PlanOrderServiceImpl extends BaseServiceImpl<PlanOrderMapper, PlanOrder> implements PlanOrderService {
    @Override
    public IPage<PlanOrderModel> getPlanOrderList(Page<PlanOrderModel> page, JSONObject search, String deptcode) {
        return baseMapper.getPlanOrderList(page, search, deptcode);
    }

    @Override
    public PlanOrderModel getPlanOrderByID(String id) {
        return baseMapper.getPlanOrderByID(id);
    }

    @Override
    public String getMaxSeq(String projectno) {
        return baseMapper.getMaxSeq(projectno);
    }

    @Override
    public PlanOrderModel getTopPlanOrder(String projectno, String arcodice) {
        return baseMapper.getTopPlanOrder(projectno, arcodice);
    }
}
