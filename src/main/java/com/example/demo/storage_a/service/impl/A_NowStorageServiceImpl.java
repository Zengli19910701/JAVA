package com.example.demo.storage_a.service.impl;

import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.NowStorage;
import com.example.demo.storage.mapper.NowStorageMapper;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.NowStorageModel;
import com.example.demo.storage.service.NowStorageService;
import com.example.demo.storage_a.entity.A_NowStorage;
import com.example.demo.storage_a.mapper.A_NowStorageMapper;
import com.example.demo.storage_a.model.A_NowStorageDetailModel;
import com.example.demo.storage_a.model.A_NowStorageModel;
import com.example.demo.storage_a.service.A_NowStorageService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class A_NowStorageServiceImpl extends BaseServiceImpl<A_NowStorageMapper, A_NowStorage> implements A_NowStorageService {
    public Map<String, Object> queryNowStorageList(Map<String, Object> params) {
        String search = params.get("search").toString();
        String roomId = params.get("roomId").toString();

        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size+1;
        Integer endNum = current * size;

        Map<String,Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        map.put("search", search);
        map.put("roomId", roomId);
        List<A_NowStorageModel> records = baseMapper.queryNowStorageList(map);
        Integer totalCount = baseMapper.totalNowStorage(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return pageMap;
    }


    public Map<String, Object> findNowStorageDetailListByInventoryId(Map<String, Object> params) {
        String inventoryId = params.get("inventoryId").toString();
        String roomId = params.get("roomId").toString();
        Map<String,Object> map = new HashMap<>();
        map.put("inventoryId", inventoryId);
        map.put("roomId", roomId);
        List<A_NowStorageDetailModel> records = baseMapper.findNowStorageDetailListByInventoryId(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        return pageMap;
    }

}