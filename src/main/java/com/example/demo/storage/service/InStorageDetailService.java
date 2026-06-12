package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.InStorage;
import com.example.demo.storage.entity.InStorageDetail;
import com.example.demo.storage.model.InStorageDetailListModel;
import com.example.demo.storage.model.InStorageDetailModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface InStorageDetailService extends IBaseService<InStorageDetail> {
    //  列出所有的入库信息 （入库明细）
    List<InStorageDetailListModel> queryInStorageDetailList(Map<String, Object> map);
    int totalInStorageDetail(Map<String, Object> map);
    InStorageDetailModel GetInstorageDetail(String id);


}