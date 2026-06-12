package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH422;
import com.example.demo.cargoDataAnalysis.mapper.RdNH422Mapper;
import com.example.demo.cargoDataAnalysis.model.RdNH422Model;
import com.example.demo.cargoDataAnalysis.service.RdNH422Service;
import org.springframework.stereotype.Service;

@Service
public class RdNH422ServiceImpl extends BaseServiceImpl<RdNH422Mapper, RdNH422> implements RdNH422Service {
    @Override
    public IPage<RdNH422Model> getRDList(Page<RdNH422Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
