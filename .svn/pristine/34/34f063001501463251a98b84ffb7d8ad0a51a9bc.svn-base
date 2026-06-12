package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.Device;
import com.example.demo.device.entity.DeviceCategory;
import com.example.demo.device.entity.DeviceType;
import com.example.demo.device.entity.SdocList;
import com.example.demo.device.mapper.DeviceMapper;
import com.example.demo.device.mapper.SdocListMapper;
import com.example.demo.device.model.DeviceCategoryTreeModel;
import com.example.demo.device.model.DeviceModel;
import com.example.demo.device.model.SdocListModel;
import com.example.demo.device.service.DeviceCategoryService;
import com.example.demo.device.service.DeviceService;
import com.example.demo.device.service.DeviceTypeService;
import com.example.demo.device.service.SdocListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SdocListServiceImpl extends BaseServiceImpl<SdocListMapper, SdocList> implements SdocListService {


    public IPage<SdocListModel> queryDeviceList(Page<SdocListModel> page, List<String> sybms, String search) {
        return baseMapper.queryDeviceList(page, sybms, search);
    }

    public List<Map<String,Object>> getFirstDeptname(String userId) {

        return baseMapper.getFirstDeptname(userId);
    }

    public List<Map<String,Object>> queryDeviceDeptTree() {

        return baseMapper.queryDeviceDeptTree();
    }

}