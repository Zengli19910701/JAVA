package com.example.demo.machineDataAnalysis.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.machineDataAnalysis.entity.DeviHistoryStatus;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface DeviHistoryStatusService extends IBaseService<DeviHistoryStatus> {
//    List<ZDModel> getModelByshipID(String shipid);
}
