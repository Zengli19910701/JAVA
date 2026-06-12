package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.Device;
import com.example.demo.device.entity.DeviceCategory;
import com.example.demo.device.entity.DeviceType;
import com.example.demo.device.mapper.DeviceMapper;
import com.example.demo.device.model.DeviceCategoryTreeModel;
import com.example.demo.device.model.DeviceModel;
import com.example.demo.device.service.DeviceCategoryService;
import com.example.demo.device.service.DeviceService;
import com.example.demo.device.service.DeviceTypeService;
import com.example.demo.device.utils.FindsDeviceCategoryChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class DeviceServiceImpl extends BaseServiceImpl<DeviceMapper, Device> implements DeviceService {

    @Autowired
    DeviceCategoryService deviceCategoryService;
    @Autowired
    DeviceTypeService deviceTypeService;


    public List<DeviceCategoryTreeModel> queryTree() {
        QueryWrapper<DeviceCategory> queryWrapper = new QueryWrapper<DeviceCategory>()
                .eq("hide_flag", "0")
                .orderByAsc("sort_path", "category_name");

        List<DeviceCategory> ist = deviceCategoryService.list(queryWrapper);
        List<DeviceCategoryTreeModel> list = FindsDeviceCategoryChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }

    public List<DeviceType> queryDeviceTypeList(Map<String, Object> params) {
        String firstDataId = params.get("firstDataId").toString();
//        String search = params.get("search").toString();
        //将树的子ID封装成 idList
        QueryWrapper<DeviceCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");

        List<DeviceCategory> ist = deviceCategoryService.list(wrapper);
        List<String> idList = FindsDeviceCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        QueryWrapper<DeviceType> queryWrapper = new QueryWrapper<DeviceType>()
//                .eq(StringUtils.isNotBlank(firstDataId),"category_id",firstDataId)
//                选择所选项的数据及其子数据
                .in(StringUtils.isNoneBlank(firstDataId), "category_id", idList);
        List<DeviceType> list = deviceTypeService.list(queryWrapper);
        return list;
    }

    @Override
    public List<Map<String, Object>> SelectSFEquipmentList() {
        return baseMapper.SelectSFEquipmentList();
    }


    public IPage<DeviceModel> queryDeviceList(Page<DeviceModel> page, String categoryId, String typeId, String search) {
        return baseMapper.queryDeviceList(page, categoryId, typeId, search);
    }

    @Override
    public List<Map<String, Object>> SelectEquipmentList() {
        return baseMapper.SelectEquipmentList();
    }

}