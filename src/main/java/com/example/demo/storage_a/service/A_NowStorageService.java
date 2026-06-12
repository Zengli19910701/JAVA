package com.example.demo.storage_a.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage_a.entity.A_NowStorage;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Transactional
public interface A_NowStorageService extends IBaseService<A_NowStorage> {
    //当前库存量列表
    Map<String,Object> queryNowStorageList(Map<String, Object> map);

    //库存详情列表下拉详情
    Map<String,Object> findNowStorageDetailListByInventoryId(Map<String, Object> map);

}