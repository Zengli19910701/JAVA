package com.example.demo.storage_a.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.model.BasProcessModel;
import com.example.demo.storage_a.entity.A_OutStorage;
import com.example.demo.storage_a.mapper.A_OutStorageMapper;
import com.example.demo.storage_a.model.A_OutStorageDetailModel;
import com.example.demo.storage_a.model.A_OutStorageModel;
import com.example.demo.storage_a.service.A_OutStorageService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class A_OutStorageServiceImpl extends BaseServiceImpl<A_OutStorageMapper, A_OutStorage> implements A_OutStorageService {
    //  工序信息列表
    public Map<String,Object> queryOutStorageList(Map<String,Object> params) {

//        String search = params.get("search").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
//        map.put("search", search);
        List<A_OutStorageModel> records = baseMapper.queryOutStorageList(map);
        Integer totalCount = baseMapper.totalOutStorage(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }

    //  入库单详情列表
    public Map<String,Object> queryOutStorageDetailByOutStorageId(Map<String,Object> params) {

        String outStorageId = params.get("outStorageId").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        map.put("outStorageId", outStorageId);
        List<A_OutStorageDetailModel> records = baseMapper.queryOutStorageDetailByOutStorageId(map);
        Integer totalCount = baseMapper.totalOutStorageDetail(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }
}