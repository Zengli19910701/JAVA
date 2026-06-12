package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.OutStorage;
import com.example.demo.storage.mapper.OutStorageMapper;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.OutStorageDetailModel;
import com.example.demo.storage.service.OutStorageService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class OutStorageServiceImpl extends BaseServiceImpl<OutStorageMapper, OutStorage> implements OutStorageService {
    //OutStorage 的列表
    public List<OutStorage> queryOutStorageList(Map<String, Object> map) {
        return baseMapper.queryOutStorageList(map);
    }

    public int totalOutStorage(Map<String, Object> map) {
        return baseMapper.totalOutStorage(map);
    }

    public List<NowStorageDetailModel> queryNowStorageDetailList(Map<String, Object> map) {
        return baseMapper.queryNowStorageDetailList(map);
    }
    public int totalNowStorageDetail(Map<String, Object> map) {
        return baseMapper.totalNowStorageDetail(map);
    }

    public List<OutStorageDetailModel> queryOutStorageDetailByOutStorageId(String outStorageId) {
        return baseMapper.queryOutStorageDetailByOutStorageId(outStorageId);
    }

}