package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH426FM;
import com.example.demo.cargoDataAnalysis.mapper.RdNH426FMMapper;
import com.example.demo.cargoDataAnalysis.model.RdNH426FMModel;
import com.example.demo.cargoDataAnalysis.service.RdNH426FMService;
import org.springframework.stereotype.Service;

@Service
public class RdNH426FMServiceImpl extends BaseServiceImpl<RdNH426FMMapper, RdNH426FM> implements RdNH426FMService {
    @Override
    public IPage<RdNH426FMModel> getRDList(Page<RdNH426FMModel> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
