package com.example.demo.storage_a.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage_a.entity.A_OutStorage;
import com.example.demo.storage_a.model.A_OutStorageDetailModel;
import com.example.demo.storage_a.model.A_OutStorageModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface A_OutStorageMapper extends BaseMapper<A_OutStorage> {
    //  入库单列表
    List<A_OutStorageModel> queryOutStorageList(Map<String, Object> map);
    int totalOutStorage(Map<String, Object> map);

    //通过入库单ID 查询出 入库单详情
    List<A_OutStorageDetailModel> queryOutStorageDetailByOutStorageId(Map<String, Object> map);
    int totalOutStorageDetail(Map<String, Object> map);
}
