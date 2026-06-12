package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.cargoDataAnalysis.entity.CargoCurrentStatus;
import com.example.demo.cargoDataAnalysis.entity.CargoHistoryStatus;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CargoCurrentStatusMapper extends BaseMapper<CargoCurrentStatus> {
    Boolean updateCargoCurrentStatus(CargoHistoryStatus cargoHistoryStatus);
}
