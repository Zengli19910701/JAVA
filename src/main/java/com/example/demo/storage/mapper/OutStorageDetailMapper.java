package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.OutStorageDetail;
import com.example.demo.storage.model.InStorageDetailListModel;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.model.OutStorageDetailListModel;
import com.example.demo.storage.model.OutStorageDetailModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface OutStorageDetailMapper extends BaseMapper<OutStorageDetail> {
    List<OutStorageDetailListModel> queryOutStorageDetailList(Map<String, Object> map);

    int totalOutStorageDetail(Map<String, Object> map);

    String selectInstorageId(String id);

    OutStorageDetailModel GetOutstorageDetail(String id);
}
