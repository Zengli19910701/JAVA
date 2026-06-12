package com.example.demo.storage_a.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage_a.entity.A_StorageOLReport;
import com.example.demo.storage_a.mapper.A_StorageOLReportMapper;
import com.example.demo.storage_a.model.A_StorageOLReportDetailModel;
import com.example.demo.storage_a.model.A_StorageOLReportModel;
import com.example.demo.storage_a.service.A_StorageOLReportService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class A_StorageOLReportServiceImpl extends BaseServiceImpl<A_StorageOLReportMapper, A_StorageOLReport> implements A_StorageOLReportService {
    //  工序信息列表
    public Map<String,Object> queryStorageOLReportList(Map<String,Object> params) {

//        String search = params.get("search").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
//        map.put("search", search);
        List<A_StorageOLReportModel> records = baseMapper.queryStorageOLReportList(map);
        Integer totalCount = baseMapper.totalStorageOLReport(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }

    //  入库单详情列表
    public Map<String,Object> queryStorageOLReportDetailByStorageOLReportId(Map<String,Object> params) {

        String storageOLReportId = params.get("storageOLReportId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        map.put("storageOLReportId", storageOLReportId);
        List<A_StorageOLReportDetailModel> records = baseMapper.queryStorageOLReportDetailByStorageOLReportId(map);
        Integer totalCount = baseMapper.totalStorageOLReport(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }
}