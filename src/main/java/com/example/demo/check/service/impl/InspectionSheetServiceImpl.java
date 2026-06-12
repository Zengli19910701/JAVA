package com.example.demo.check.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.check.entity.InspectionSheet;
import com.example.demo.check.mapper.InspectionSheetMapper;
import com.example.demo.check.service.InspectionSheetService;
import org.springframework.stereotype.Service;

@Service
public class InspectionSheetServiceImpl extends BaseServiceImpl<InspectionSheetMapper, InspectionSheet> implements InspectionSheetService {
    public IPage<InspectionSheet> queryInspectionSheetList(Page<InspectionSheet> page, String search) {
        return baseMapper.queryInspectionSheetList(page, search);
    }
}