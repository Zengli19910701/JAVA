package com.example.demo.machineDataAnalysis.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.machineDataAnalysis.entity.DeviCurrentStatus;
import com.example.demo.machineDataAnalysis.entity.DeviHistoryStatus;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface DeviCurrentStatusService extends IBaseService<DeviCurrentStatus> {

    Boolean updateDeviceCurrentStatus(DeviHistoryStatus deviHistoryStatus);

}
