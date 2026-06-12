package com.example.demo.storage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.NowStorage;
import com.example.demo.storage.mapper.NowStorageMapper;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.NowStorageModel;
import com.example.demo.storage.service.NowStorageService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@DS("slave1")
@Service
public class NowStorageServiceImpl extends BaseServiceImpl<NowStorageMapper, NowStorage> implements NowStorageService {
    public IPage<NowStorageModel> queryNowStorageList(Page<NowStorageModel> page, @Param("search") String search)
    {
        return baseMapper.queryNowStorageList(page, search);
    }

    public int totalNowStorage(Map<String, Object> map) {
        return baseMapper.totalNowStorage(map);
    }

    public List<NowStorageDetailModel> findNowStorageDetailListByInventoryId(Map<String, Object> map) {
        return baseMapper.findNowStorageDetailListByInventoryId(map);
    }

    public int updateNo(Integer amountOfStock,String instorageDetailId){
        return baseMapper.updateNo( amountOfStock, instorageDetailId);
    }

    public int selectStock(String instorageDetailId){
        return baseMapper.selectStock(instorageDetailId);
    }
}