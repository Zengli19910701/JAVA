package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csicit.ace.bpm.BpmManager;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.mapper.QmsInspectionSheetMapper;
import com.example.demo.station.service.IQmsInspectionSheetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QmsInspectionSheetServiceImpl extends ServiceImpl<QmsInspectionSheetMapper, QmsInspectionSheet> implements IQmsInspectionSheetService {
    @Autowired
    BpmManager bpmManager;

    @Override
    public boolean addInspection(QmsInspectionSheet qmsInspectionSheet) {
        if(!save(qmsInspectionSheet)){
            return false;
        }

        // 创建流程实例
        bpmManager.createFlowInstanceByCode(qmsInspectionSheet.getFlowCode(),qmsInspectionSheet.getId());
        return true;
    }
}
