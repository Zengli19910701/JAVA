package com.example.demo.station.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.station.entity.QmsInspectionSheet;

public interface IQmsInspectionSheetService extends IService<QmsInspectionSheet> {
    boolean addInspection(QmsInspectionSheet qmsInspectionSheet);
}
