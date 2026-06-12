package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.OutStorage;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.OutStorageDetailModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface OutStorageMapper extends BaseMapper<OutStorage> {
    //OutStorage 的列表
    List<OutStorage> queryOutStorageList(Map<String, Object> map);
    int totalOutStorage(Map<String, Object> map);

    //当前库存列表
    List<NowStorageDetailModel> queryNowStorageDetailList(Map<String, Object> map);
    int totalNowStorageDetail(Map<String, Object> map);

    List<OutStorageDetailModel> queryOutStorageDetailByOutStorageId(String outStorageId);

}
