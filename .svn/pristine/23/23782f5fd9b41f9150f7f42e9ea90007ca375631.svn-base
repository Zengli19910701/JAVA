package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.AlarmShips;
import com.example.demo.cargoDataAnalysis.mapper.AlarmShipsMapper;
import com.example.demo.cargoDataAnalysis.model.AlarmShipsModel;
import com.example.demo.cargoDataAnalysis.service.AlarmShipsS1Service;
import org.springframework.stereotype.Service;

@Service
@DS("slave2")
public class AlarmShipsS1ServiceImpl extends BaseServiceImpl<AlarmShipsMapper, AlarmShips> implements AlarmShipsS1Service {
    @Override
    public IPage<AlarmShipsModel> getAlarmList(Page<AlarmShipsModel> page, String shipname, String stime, String etime) {
        return baseMapper.getAlarmList(page,shipname,stime,etime);
    }
}
