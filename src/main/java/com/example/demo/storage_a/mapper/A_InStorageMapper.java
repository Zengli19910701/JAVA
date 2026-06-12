package com.example.demo.storage_a.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.basic.model.BasProcessModel;
import com.example.demo.storage.entity.InStorage;
import com.example.demo.storage.model.InStorageModel;
import com.example.demo.storage_a.entity.A_InStorage;
import com.example.demo.storage_a.model.A_InStorageDetailModel;
import com.example.demo.storage_a.model.A_InStorageModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface A_InStorageMapper extends BaseMapper<A_InStorage> {
    //  入库单列表
    List<A_InStorageModel> queryInStorageList(Map<String, Object> map);
    int totalInStorage(Map<String, Object> map);

    //通过入库单ID 查询出 入库单详情
    List<A_InStorageDetailModel> queryInStorageDetailByInStorageId(Map<String, Object> map);
    int totalInStorageDetail(Map<String, Object> map);
}
