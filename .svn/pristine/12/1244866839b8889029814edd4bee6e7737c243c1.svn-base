package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH426XH;
import com.example.demo.cargoDataAnalysis.mapper.RdNH426XHMapper;
import com.example.demo.cargoDataAnalysis.model.RdNH426XHModel;
import com.example.demo.cargoDataAnalysis.service.RdNH426XHService;
import org.springframework.stereotype.Service;

@Service
public class RdNH426XHServiceImpl  extends BaseServiceImpl<RdNH426XHMapper, RdNH426XH> implements RdNH426XHService {
    @Override
    public IPage<RdNH426XHModel> getRDList(Page<RdNH426XHModel> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
