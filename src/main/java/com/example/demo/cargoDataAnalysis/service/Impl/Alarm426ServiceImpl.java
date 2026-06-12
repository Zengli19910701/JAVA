package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.Alarm426;
import com.example.demo.cargoDataAnalysis.mapper.Alarm426Mapper;
import com.example.demo.cargoDataAnalysis.model.Alarm426Model;
import com.example.demo.cargoDataAnalysis.service.Alarm426Service;
import org.springframework.stereotype.Service;

@Service
public class Alarm426ServiceImpl  extends BaseServiceImpl<Alarm426Mapper, Alarm426> implements Alarm426Service {
    @Override
    public IPage<Alarm426Model> getRDList(Page<Alarm426Model> page, String stime, String etime) {
        return baseMapper.getRDList(page,stime,etime);
    }

    @Override
    public IPage<Alarm426Model> getAlarmingList(Page<Alarm426Model> page, String stime, String etime) {
        return baseMapper.getAlarmingList(page,stime,etime);
    }
}
