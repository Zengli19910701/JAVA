package com.example.demo.cargoDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.AlarmShips;
import com.example.demo.cargoDataAnalysis.mapper.AlarmShipsMapper;
import com.example.demo.cargoDataAnalysis.model.AlarmShipsModel;
import com.example.demo.cargoDataAnalysis.service.AlarmShipsService;
import org.springframework.stereotype.Service;

@Service
public class AlarmShipsServiceImpl extends BaseServiceImpl<AlarmShipsMapper, AlarmShips> implements AlarmShipsService {
    @Override
    public IPage<AlarmShipsModel> getAlarmList(Page<AlarmShipsModel> page, String shipname, String stime, String etime) {
        return baseMapper.getAlarmList(page,shipname,stime,etime);
    }
}
