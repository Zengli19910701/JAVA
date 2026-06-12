package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.OutStorageDetail;
import com.example.demo.storage.model.OutStorageDetailListModel;
import com.example.demo.storage.model.OutStorageDetailModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface OutStorageDetailService extends IBaseService<OutStorageDetail> {
    //出库单明细列表
    List<OutStorageDetailListModel> queryOutStorageDetailList(Map<String, Object> map);
    int totalOutStorageDetail(Map<String, Object> map);
    String selectInstorageId(String id);
    OutStorageDetailModel GetOutstorageDetail(String id);
}