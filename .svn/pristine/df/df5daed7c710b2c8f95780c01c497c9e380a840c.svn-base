package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.SdocList;
import com.example.demo.device.model.DeviceModel;
import com.example.demo.device.model.SdocListModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface SdocListService extends IBaseService<SdocList> {

    IPage<SdocListModel> queryDeviceList(Page<SdocListModel> page,  List<String> sybms, String search);

    List<Map<String,Object>> getFirstDeptname(String userId);

    List<Map<String,Object>> queryDeviceDeptTree();

}