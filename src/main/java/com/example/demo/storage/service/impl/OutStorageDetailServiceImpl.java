package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.OutStorageDetail;
import com.example.demo.storage.mapper.OutStorageDetailMapper;
import com.example.demo.storage.model.OutStorageDetailListModel;
import com.example.demo.storage.model.OutStorageDetailModel;
import com.example.demo.storage.service.OutStorageDetailService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OutStorageDetailServiceImpl extends BaseServiceImpl<OutStorageDetailMapper, OutStorageDetail> implements OutStorageDetailService {
    public List<OutStorageDetailListModel> queryOutStorageDetailList(Map<String, Object> map) {
        return baseMapper.queryOutStorageDetailList(map);
    }

    public int totalOutStorageDetail(Map<String, Object> map) {
        return baseMapper.totalOutStorageDetail(map);
        }

    public String selectInstorageId(String id){
        return baseMapper.selectInstorageId(id);
    }

    public OutStorageDetailModel GetOutstorageDetail(String id){
        return baseMapper.GetOutstorageDetail(id);
    }
}