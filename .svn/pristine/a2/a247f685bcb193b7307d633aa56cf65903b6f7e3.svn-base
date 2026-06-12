package com.example.demo.cargoDataAnalysis.service.Impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.cargoDataAnalysis.entity.CargoCurrentStatus;
import com.example.demo.cargoDataAnalysis.entity.CargoHistoryStatus;
import com.example.demo.cargoDataAnalysis.mapper.CargoCurrentStatusMapper;
import com.example.demo.cargoDataAnalysis.service.CargoCurrentStatusService;
import org.springframework.stereotype.Service;

@Service
public class CargoCurrentStatusServiceImpl extends BaseServiceImpl<CargoCurrentStatusMapper, CargoCurrentStatus> implements CargoCurrentStatusService {

    @Override
    public Boolean updateCargoCurrentStatus(CargoHistoryStatus cargoHistoryStatus){
        return  baseMapper.updateCargoCurrentStatus(cargoHistoryStatus);
    }
}
