package com.example.demo.storage_a.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.model.BasProcessModel;
import com.example.demo.storage.model.InStorageModel;
import com.example.demo.storage_a.entity.A_InStorage;
import com.example.demo.storage_a.mapper.A_InStorageMapper;
import com.example.demo.storage_a.model.A_InStorageDetailModel;
import com.example.demo.storage_a.model.A_InStorageModel;
import com.example.demo.storage_a.service.A_InStorageService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class A_InStorageServiceImpl extends BaseServiceImpl<A_InStorageMapper, A_InStorage> implements A_InStorageService {
    //  工序信息列表
    public Map<String,Object> queryInStorageList(Map<String,Object> params) {

//        String search = params.get("search").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
//        map.put("search", search);
        List<A_InStorageModel> records = baseMapper.queryInStorageList(map);
        Integer totalCount = baseMapper.totalInStorage(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }

    //  入库单详情列表
    public Map<String,Object> queryInStorageDetailByInStorageId(Map<String,Object> params) {

        String inStorageId = params.get("inStorageId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        map.put("inStorageId", inStorageId);
        List<A_InStorageDetailModel> records = baseMapper.queryInStorageDetailByInStorageId(map);
        Integer totalCount = baseMapper.totalInStorageDetail(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }
}