package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.Inspection;
import com.example.demo.device.model.InspectionModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface InspectionService extends IBaseService<Inspection> {
    //  巡检信息列表
    IPage<InspectionModel> queryInspectionList(Page<InspectionModel> page, String deviceId, String search);
}