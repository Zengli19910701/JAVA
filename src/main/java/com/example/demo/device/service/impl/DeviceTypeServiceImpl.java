package com.example.demo.device.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.DeviceType;
import com.example.demo.device.mapper.DeviceTypeMapper;
import com.example.demo.device.service.DeviceTypeService;
import org.springframework.stereotype.Service;

@Service
public class DeviceTypeServiceImpl extends BaseServiceImpl<DeviceTypeMapper, DeviceType> implements DeviceTypeService {
}