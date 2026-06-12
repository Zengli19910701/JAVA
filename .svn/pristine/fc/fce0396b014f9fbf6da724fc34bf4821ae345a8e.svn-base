package com.example.demo.storage_a.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage_a.entity.A_StorageCheck;
import com.example.demo.storage_a.model.A_StorageCheckDetailModel;
import com.example.demo.storage_a.model.A_StorageCheckModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface A_StorageCheckMapper extends BaseMapper<A_StorageCheck> {
    //  入库单列表
    List<A_StorageCheckModel> queryStorageCheckList(Map<String, Object> map);
    int totalStorageCheck(Map<String, Object> map);

    //通过入库单ID 查询出 入库单详情
    List<A_StorageCheckDetailModel> queryStorageCheckDetailByStorageCheckId(Map<String, Object> map);
    int totalStorageCheckDetail(Map<String, Object> map);
}
