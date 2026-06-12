package com.example.demo.check.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.check.entity.InspectionStandard;
import com.example.demo.check.mapper.InspectionStandardMapper;
import com.example.demo.check.model.InspectionStandardModel;
import com.example.demo.check.service.InspectionStandardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InspectionStandardServiceImpl extends BaseServiceImpl<InspectionStandardMapper, InspectionStandard> implements InspectionStandardService {

    @Autowired
    BasInventoryCategoryService basInventoryCategoryService;

    public IPage<InspectionStandardModel> queryInspectionStandardList(Page<InspectionStandardModel> page, List<String> idList, List<String> inspectionFlagList, String search) {
        return baseMapper.queryInspectionStandardList(page, idList, inspectionFlagList, search);
    }

    public InspectionStandardModel findInspectionStandardInfo(String id) {
        return baseMapper.findInspectionStandardInfo(id);
    }

}