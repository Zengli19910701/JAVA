package com.example.demo.device.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.DeviceType;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface DeviceTypeService extends IBaseService<DeviceType> {

}