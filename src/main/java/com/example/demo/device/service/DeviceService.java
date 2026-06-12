package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.Device;
import com.example.demo.device.entity.DeviceType;
import com.example.demo.device.model.DeviceCategoryTreeModel;
import com.example.demo.device.model.DeviceModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface DeviceService extends IBaseService<Device> {

    List<DeviceCategoryTreeModel> queryTree();

    List<DeviceType> queryDeviceTypeList(Map<String, Object> map);
    List<Map<String,Object>>   SelectSFEquipmentList();

    IPage<DeviceModel> queryDeviceList(Page<DeviceModel> page, String categoryId, String typeId,String search);

    List<Map<String,Object>> SelectEquipmentList();
}