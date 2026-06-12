package com.example.demo.storage_a.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage_a.entity.A_StorageCheck;
import com.example.demo.storage_a.entity.A_StorageOLReport;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Transactional
public interface A_StorageOLReportService extends IBaseService<A_StorageOLReport> {

    //  入库单列表
    Map<String,Object> queryStorageOLReportList(Map<String,Object> params);

    //  入库单详情列表
    Map<String,Object> queryStorageOLReportDetailByStorageOLReportId(Map<String,Object> params);
}