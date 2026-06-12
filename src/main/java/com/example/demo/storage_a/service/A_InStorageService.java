package com.example.demo.storage_a.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.model.BasProcessModel;
import com.example.demo.storage_a.entity.A_InStorage;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface A_InStorageService extends IBaseService<A_InStorage> {

    //  入库单列表
    Map<String,Object> queryInStorageList(Map<String,Object> params);

    //  入库单详情列表
    Map<String,Object> queryInStorageDetailByInStorageId(Map<String,Object> params);
}