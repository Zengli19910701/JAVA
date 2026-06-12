package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH424;
import com.example.demo.cargoDataAnalysis.mapper.RdNH424Mapper;
import com.example.demo.cargoDataAnalysis.service.RdNH424S1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class RdNH424S1ServiceImpl extends BaseServiceImpl<RdNH424Mapper, RdNH424> implements RdNH424S1Service {
    @Override
    public void insertDt(RdNH424 rd) {
        baseMapper.insertDt(rd);
    }
}
