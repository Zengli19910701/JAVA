package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH432;
import com.example.demo.cargoDataAnalysis.mapper.RdNH432Mapper;
import com.example.demo.cargoDataAnalysis.model.RdNH432Model;
import com.example.demo.cargoDataAnalysis.service.RdNH432Service;
import org.springframework.stereotype.Service;

@Service
public class RdNH432ServiceImpl extends BaseServiceImpl<RdNH432Mapper, RdNH432> implements RdNH432Service {
    @Override
    public IPage<RdNH432Model> getRDList(Page<RdNH432Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
