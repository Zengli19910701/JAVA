package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.cargoDataAnalysis.entity.CargoAlarmInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CargoStatusMapper extends BaseMapper<CargoAlarmInfo> {
    Boolean updateCargoStatus(CargoAlarmInfo cargoAlarmInfo);
}

