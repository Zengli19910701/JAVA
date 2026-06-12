package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH426ZJ;
import com.example.demo.cargoDataAnalysis.mapper.RdNH426ZJMapper;
import com.example.demo.cargoDataAnalysis.model.RdNH426ZJModel;
import com.example.demo.cargoDataAnalysis.service.RdNH426ZJService;
import org.springframework.stereotype.Service;

@Service
public class RdNH426ZJServiceImpl extends BaseServiceImpl<RdNH426ZJMapper, RdNH426ZJ> implements RdNH426ZJService {
    @Override
    public IPage<RdNH426ZJModel> getRDList(Page<RdNH426ZJModel> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
