package com.example.demo.storage_a.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage_a.entity.A_InStorageDetail;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface A_InStorageDetailService extends IBaseService<A_InStorageDetail> {
}