package com.example.demo.storage_a.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage_a.entity.A_StorageCheck;
import com.example.demo.storage_a.mapper.A_StorageCheckMapper;
import com.example.demo.storage_a.model.A_StorageCheckDetailModel;
import com.example.demo.storage_a.model.A_StorageCheckModel;
import com.example.demo.storage_a.service.A_StorageCheckService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class A_StorageCheckServiceImpl extends BaseServiceImpl<A_StorageCheckMapper, A_StorageCheck> implements A_StorageCheckService {
    //  工序信息列表
    public Map<String,Object> queryStorageCheckList(Map<String,Object> params) {

//        String search = params.get("search").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
//        map.put("search", search);
        List<A_StorageCheckModel> records = baseMapper.queryStorageCheckList(map);
        Integer totalCount = baseMapper.totalStorageCheck(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }

    //  入库单详情列表
    public Map<String,Object> queryStorageCheckDetailByStorageCheckId(Map<String,Object> params) {

        String storageCheckId = params.get("storageCheckId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        map.put("storageCheckId", storageCheckId);
        List<A_StorageCheckDetailModel> records = baseMapper.queryStorageCheckDetailByStorageCheckId(map);
        Integer totalCount = baseMapper.totalStorageCheckDetail(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }
}