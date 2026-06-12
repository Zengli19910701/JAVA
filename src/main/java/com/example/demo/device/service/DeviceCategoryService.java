package com.example.demo.device.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.DeviceCategory;
import com.example.demo.device.model.DeviceCategoryTreeModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface DeviceCategoryService extends IBaseService<DeviceCategory> {
    List<DeviceCategoryTreeModel> queryTree();

    List<String> queryChildIdList(String id);
}