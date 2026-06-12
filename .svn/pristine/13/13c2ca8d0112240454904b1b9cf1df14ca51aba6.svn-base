package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.OutStorage;
import com.example.demo.storage.model.InStorageModel;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.OutStorageDetailModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface OutStorageService extends IBaseService<OutStorage> {
    //OutStorage 的列表
    List<OutStorage> queryOutStorageList(Map<String, Object> map);
    int totalOutStorage(Map<String, Object> map);

    //当前库存列表
    List<NowStorageDetailModel> queryNowStorageDetailList(Map<String, Object> map);
    int totalNowStorageDetail(Map<String, Object> map);

    //出库单详情列表
    List<OutStorageDetailModel> queryOutStorageDetailByOutStorageId(String outStorageId);

}