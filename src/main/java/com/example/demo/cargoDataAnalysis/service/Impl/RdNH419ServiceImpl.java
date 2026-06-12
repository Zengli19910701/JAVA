package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH419;
import com.example.demo.cargoDataAnalysis.mapper.RdNH419Mapper;
import com.example.demo.cargoDataAnalysis.model.RdNH419Model;
import com.example.demo.cargoDataAnalysis.service.RdNH419Service;
import org.springframework.stereotype.Service;

@Service
public class RdNH419ServiceImpl extends BaseServiceImpl<RdNH419Mapper, RdNH419> implements RdNH419Service {
    @Override
    public IPage<RdNH419Model> getRDList(Page<RdNH419Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
