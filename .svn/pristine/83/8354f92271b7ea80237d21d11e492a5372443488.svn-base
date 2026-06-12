package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH418;
import com.example.demo.cargoDataAnalysis.mapper.RdNH418Mapper;
import com.example.demo.cargoDataAnalysis.model.RdNH418Model;
import com.example.demo.cargoDataAnalysis.service.RdNH418Service;
import org.springframework.stereotype.Service;

@Service
public class RdNH418ServiceImpl extends BaseServiceImpl<RdNH418Mapper, RdNH418> implements RdNH418Service {
    @Override
    public IPage<RdNH418Model> getRDList(Page<RdNH418Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
