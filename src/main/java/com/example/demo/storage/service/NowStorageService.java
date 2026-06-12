package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.NowStorage;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.NowStorageModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface NowStorageService extends IBaseService<NowStorage> {
    //当前库存量列表
    IPage<NowStorageModel> queryNowStorageList(Page<NowStorageModel> page, @Param("search") String search);
    int totalNowStorage(Map<String, Object> map);

    //库存详情列表下拉详情
    List<NowStorageDetailModel> findNowStorageDetailListByInventoryId(Map<String, Object> map);

    int updateNo(Integer amountOfStock,String instorageDetailId);

    int selectStock(String intorageDetailId);
}