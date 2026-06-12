package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH426SJB;
import com.example.demo.cargoDataAnalysis.mapper.RdNH426SJBMapper;
import com.example.demo.cargoDataAnalysis.model.RdNH426SJBModel;
import com.example.demo.cargoDataAnalysis.service.RdNH426SJBService;
import org.springframework.stereotype.Service;

@Service
public class RdNH426SJBServiceImpl  extends BaseServiceImpl<RdNH426SJBMapper, RdNH426SJB> implements RdNH426SJBService {
    @Override
    public IPage<RdNH426SJBModel> getRDList(Page<RdNH426SJBModel> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
