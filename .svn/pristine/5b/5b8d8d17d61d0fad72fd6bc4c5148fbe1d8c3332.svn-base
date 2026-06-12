package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.InStorageDetail;
import com.example.demo.storage.mapper.InStorageDetailMapper;
import com.example.demo.storage.model.InStorageDetailListModel;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.service.InStorageDetailService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class InStorageDetailServiceImpl extends BaseServiceImpl<InStorageDetailMapper, InStorageDetail> implements InStorageDetailService {
    public List<InStorageDetailListModel> queryInStorageDetailList(Map<String, Object> map) {
        return baseMapper.queryInStorageDetailList(map);
    }

    public int totalInStorageDetail(Map<String, Object> map) {
        return baseMapper.totalInStorageDetail(map);
    }

    public InStorageDetailModel GetInstorageDetail(String id){
        return baseMapper.GetInstorageDetail(id);
    }


}