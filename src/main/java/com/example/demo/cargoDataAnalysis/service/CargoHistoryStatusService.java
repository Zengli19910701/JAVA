package com.example.demo.cargoDataAnalysis.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.CargoHistoryStatus;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface CargoHistoryStatusService extends IBaseService<CargoHistoryStatus> {
//    List<ZDModel> getModelByshipID(String shipid);
}
