package com.example.demo.storage_a.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage_a.entity.A_StorageCheck;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Transactional
public interface A_StorageCheckService extends IBaseService<A_StorageCheck> {

    //  入库单列表
    Map<String,Object> queryStorageCheckList(Map<String,Object> params);

    //  入库单详情列表
    Map<String,Object> queryStorageCheckDetailByStorageCheckId(Map<String,Object> params);
}