package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.InStorage;
import com.example.demo.storage.entity.InStorageDetail;
import com.example.demo.storage.model.InStorageDetailListModel;
import com.example.demo.storage.model.InStorageDetailModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface InStorageDetailMapper extends BaseMapper<InStorageDetail> {
    List<InStorageDetailListModel> queryInStorageDetailList(Map<String, Object> map);

    int totalInStorageDetail(Map<String, Object> map);

    InStorageDetailModel GetInstorageDetail(String id);

}
