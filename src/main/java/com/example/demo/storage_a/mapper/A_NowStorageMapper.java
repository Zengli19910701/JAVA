package com.example.demo.storage_a.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage_a.entity.A_NowStorage;
import com.example.demo.storage_a.model.A_NowStorageDetailModel;
import com.example.demo.storage_a.model.A_NowStorageModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface A_NowStorageMapper extends BaseMapper<A_NowStorage> {
    List<A_NowStorageModel> queryNowStorageList(Map<String, Object> map);

    int totalNowStorage(Map<String, Object> map);

    List<A_NowStorageDetailModel> findNowStorageDetailListByInventoryId(Map<String, Object> map);

}
