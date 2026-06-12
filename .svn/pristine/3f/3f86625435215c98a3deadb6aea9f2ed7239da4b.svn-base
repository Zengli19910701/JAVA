package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH426LLJ;
import com.example.demo.cargoDataAnalysis.mapper.RdNH426LLJMapper;
import com.example.demo.cargoDataAnalysis.model.RdNH426LLJModel;
import com.example.demo.cargoDataAnalysis.service.RdNH426LLJService;
import org.springframework.stereotype.Service;

@Service
public class RdNH426LLJServiceImpl  extends BaseServiceImpl<RdNH426LLJMapper, RdNH426LLJ> implements RdNH426LLJService {
    @Override
    public IPage<RdNH426LLJModel> getRDList(Page<RdNH426LLJModel> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
