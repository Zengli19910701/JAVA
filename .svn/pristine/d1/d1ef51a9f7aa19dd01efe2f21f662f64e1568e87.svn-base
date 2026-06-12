package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.RdNH420;
import com.example.demo.cargoDataAnalysis.mapper.RdNH420Mapper;
import com.example.demo.cargoDataAnalysis.model.RdNH420Model;
import com.example.demo.cargoDataAnalysis.service.RdNH420Service;
import org.springframework.stereotype.Service;

@Service
public class RdNH420ServiceImpl extends BaseServiceImpl<RdNH420Mapper, RdNH420> implements RdNH420Service {
    @Override
    public IPage<RdNH420Model> getRDList(Page<RdNH420Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }
}
