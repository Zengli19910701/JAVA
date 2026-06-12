package com.example.demo.machineDataAnalysis.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.machineDataAnalysis.entity.DeviceStatus;
import com.example.demo.machineDataAnalysis.mapper.DeviceStatusMapper;
import com.example.demo.machineDataAnalysis.model.DeviHistoryStatusModel;
import com.example.demo.machineDataAnalysis.service.DeviceStatusService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DeviceStatusServiceImpl extends BaseServiceImpl<DeviceStatusMapper, DeviceStatus> implements DeviceStatusService {

    @Override
    public Boolean updateDeviceStatus(DeviceStatus deviceStatus){
        return  baseMapper.updateDeviceStatus(deviceStatus);
    }

}
