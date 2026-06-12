package com.example.demo.machineDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.machineDataAnalysis.entity.DeviceStatus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DeviceStatusMapper extends BaseMapper<DeviceStatus> {
    Boolean updateDeviceStatus(DeviceStatus deviceStatus);
}

