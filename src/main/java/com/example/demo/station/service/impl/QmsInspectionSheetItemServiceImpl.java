package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.mapper.QmsInspectionSheetItemMapper;
import com.example.demo.station.service.IQmsInspectionSheetItemService;
import org.springframework.stereotype.Service;

@Service
public class QmsInspectionSheetItemServiceImpl extends ServiceImpl<QmsInspectionSheetItemMapper, QmsInspectionSheetItem> implements IQmsInspectionSheetItemService {
}
