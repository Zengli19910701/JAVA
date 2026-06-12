package com.example.demo.check.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.check.entity.InspectionSheetItem;
import com.example.demo.check.mapper.InspectionSheetItemMapper;
import com.example.demo.check.service.InspectionSheetItemService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InspectionSheetItemServiceImpl extends BaseServiceImpl<InspectionSheetItemMapper, InspectionSheetItem> implements InspectionSheetItemService {
    public List<InspectionSheetItem> queryInspectionSheetItemList(String sheetId) {
        return baseMapper.queryInspectionSheetItemList(sheetId);
    }

}