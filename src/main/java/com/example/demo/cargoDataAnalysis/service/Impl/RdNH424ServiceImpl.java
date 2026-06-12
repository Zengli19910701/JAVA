package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH424;
import com.example.demo.cargoDataAnalysis.mapper.RdNH424Mapper;
import com.example.demo.cargoDataAnalysis.model.RdNH424Model;
import com.example.demo.cargoDataAnalysis.service.RdNH424Service;
import org.springframework.stereotype.Service;

@Service
public class RdNH424ServiceImpl extends BaseServiceImpl<RdNH424Mapper, RdNH424> implements RdNH424Service {
    @Override
    public IPage<RdNH424Model> getRDList(Page<RdNH424Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
