package com.example.demo.production.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuOrder;
import com.example.demo.production.mapper.ManuOrderMapper;
import com.example.demo.production.model.ManuApartsModel;
import com.example.demo.production.model.ManuOrderModel;
import com.example.demo.production.service.ManuOrderService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ManuOrderServiceImpl extends BaseServiceImpl<ManuOrderMapper, ManuOrder> implements ManuOrderService {
    @Override
    public IPage<ManuOrderModel> getManuOrderList(Page<ManuOrderModel> page, JSONObject search, String deptcode) {
        return baseMapper.getManuOrderList(page, search, deptcode);
    }

    @Override
    public IPage<ManuOrderModel> getManuOrderListadmin(Page<ManuOrderModel> page, JSONObject search) {
        return baseMapper.getManuOrderListadmin(page, search);
    }

    @Override
    public ManuOrderModel getManuOrderByID(String id) {
        return baseMapper.getManuOrderByID(id);
    }

    @Override
    public List<Map<String, Object>> getInfo(String laId) {
        return baseMapper.getInfo(laId);
    }

    @Override
    public List<ManuApartsModel> getApartByProject(String pronum) {
        return baseMapper.getApartByProject(pronum);
    }

    @Override
    public int insOrderJobs(String newolcodice, String badqty, String oldolcodice) {
        return baseMapper.insOrderJobs(newolcodice, badqty, oldolcodice);
    }

    @Override
    public int insBom(String badqty, String newolcodice, String oldolcodice) {
        return baseMapper.insBom(badqty, newolcodice, oldolcodice);
    }

    @Override
    public int insLafafm(String userId, String newolcodice, String oldolcodice) {
        return baseMapper.insLafafm(userId, newolcodice, oldolcodice);
    }

    @Override
    public int insLapartOpInfo(String newolcodice, String oldolcodice) {
        return baseMapper.insLapartOpInfo(newolcodice, oldolcodice);
    }
}
