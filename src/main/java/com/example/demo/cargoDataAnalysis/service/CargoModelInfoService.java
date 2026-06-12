package com.example.demo.cargoDataAnalysis.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.CargoHistoryStatus;
import com.example.demo.cargoDataAnalysis.entity.CargoModelInfo;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface CargoModelInfoService extends IBaseService<CargoModelInfo> {
//    List<ZDModel> getModelByshipID(String shipid);
}
