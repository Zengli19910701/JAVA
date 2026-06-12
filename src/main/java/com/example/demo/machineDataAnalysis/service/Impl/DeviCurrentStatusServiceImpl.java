package com.example.demo.machineDataAnalysis.service.Impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.dataAnalysis.entity.ZDmodel;
import com.example.demo.dataAnalysis.mapper.ZDModelMapper;
import com.example.demo.dataAnalysis.model.ZDModel;
import com.example.demo.dataAnalysis.service.ZDModelService;
import com.example.demo.machineDataAnalysis.entity.DeviCurrentStatus;
import com.example.demo.machineDataAnalysis.entity.DeviHistoryStatus;
import com.example.demo.machineDataAnalysis.mapper.DeviCurrentStatusMapper;
import com.example.demo.machineDataAnalysis.model.DeviHistoryStatusModel;
import com.example.demo.machineDataAnalysis.service.DeviCurrentStatusService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DeviCurrentStatusServiceImpl extends BaseServiceImpl<DeviCurrentStatusMapper, DeviCurrentStatus> implements DeviCurrentStatusService {

    @Override
    public Boolean updateDeviceCurrentStatus(DeviHistoryStatus deviHistoryStatus){
        return  baseMapper.updateDeviceCurrentStatus(deviHistoryStatus);
    }
}
