package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.DeviceCategory;
import com.example.demo.device.mapper.DeviceCategoryMapper;
import com.example.demo.device.model.DeviceCategoryTreeModel;
import com.example.demo.device.service.DeviceCategoryService;
import com.example.demo.device.utils.FindsDeviceCategoryChildrenUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceCategoryServiceImpl extends BaseServiceImpl<DeviceCategoryMapper, DeviceCategory> implements DeviceCategoryService {

    public List<DeviceCategoryTreeModel> queryTree() {
        QueryWrapper<DeviceCategory> queryWrapper = new QueryWrapper<DeviceCategory>()
//                .eq("hide_flag", "0")
                .orderByAsc("sort_path", "category_name");

        List<DeviceCategory> ist = this.list(queryWrapper);
        List<DeviceCategoryTreeModel> list = FindsDeviceCategoryChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }

    public List<String> queryChildIdList(String id) {
        QueryWrapper<DeviceCategory> wrapper = new QueryWrapper<>();
        List<DeviceCategory> ist = this.list(wrapper);
        List<String> idList = FindsDeviceCategoryChildrenUtil.deepDataIdList(ist, id);
        return idList;
    }
}