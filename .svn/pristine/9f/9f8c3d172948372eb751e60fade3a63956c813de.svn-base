package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH423;
import com.example.demo.cargoDataAnalysis.mapper.RdNH423Mapper;
import com.example.demo.cargoDataAnalysis.model.RdNH423Model;
import com.example.demo.cargoDataAnalysis.service.RdNH423Service;
import org.springframework.stereotype.Service;

@Service
public class RdNH423ServiceImpl extends BaseServiceImpl<RdNH423Mapper, RdNH423> implements RdNH423Service {
    @Override
    public IPage<RdNH423Model> getRDList(Page<RdNH423Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
