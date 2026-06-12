package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH431;
import com.example.demo.cargoDataAnalysis.mapper.RdNH431Mapper;
import com.example.demo.cargoDataAnalysis.model.RdNH431Model;
import com.example.demo.cargoDataAnalysis.service.RdNH431Service;
import org.springframework.stereotype.Service;

@Service
public class RdNH431ServiceImpl  extends BaseServiceImpl<RdNH431Mapper, RdNH431> implements RdNH431Service {
    @Override
    public IPage<RdNH431Model> getRDList(Page<RdNH431Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
