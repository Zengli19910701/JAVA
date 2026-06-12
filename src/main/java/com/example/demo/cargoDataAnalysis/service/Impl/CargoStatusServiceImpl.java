package com.example.demo.cargoDataAnalysis.service.Impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.CargoAlarmInfo;
import com.example.demo.cargoDataAnalysis.mapper.CargoStatusMapper;
import com.example.demo.cargoDataAnalysis.service.CargoStatusService;
import org.springframework.stereotype.Service;

@Service
public class CargoStatusServiceImpl extends BaseServiceImpl<CargoStatusMapper, CargoAlarmInfo> implements CargoStatusService {

    @Override
    public Boolean updateCargoStatus(CargoAlarmInfo cargoAlarmInfo){
        return  baseMapper.updateCargoStatus(cargoAlarmInfo);
    }

}
