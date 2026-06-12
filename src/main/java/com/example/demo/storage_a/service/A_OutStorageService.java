package com.example.demo.storage_a.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage_a.entity.A_OutStorage;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Transactional
public interface A_OutStorageService extends IBaseService<A_OutStorage> {

    //  入库单列表
    Map<String,Object> queryOutStorageList(Map<String,Object> params);

    //  入库单详情列表
    Map<String,Object> queryOutStorageDetailByOutStorageId(Map<String,Object> params);
}