package com.example.demo.storage.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.storage.entity.StAgvPosition;
import com.example.demo.storage.entity.StappStoremanage;
import com.example.demo.storage.mapper.intelligenceWareoutMapper;
import com.example.demo.storage.mapper.wareAppscanMapper;
import com.example.demo.storage.model.intelligencOutModel;
import com.example.demo.storage.model.mmSerchModel;
import com.example.demo.storage.model.wareAppscanModel;
import com.example.demo.storage.service.intelligenceWareoutService;
import com.example.demo.storage.service.wareAppscanService;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service

public class wareAppscanServiceImpl extends BaseServiceImpl<wareAppscanMapper, StappStoremanage> implements wareAppscanService {

    @Override
    public List<wareAppscanModel> getList(@Param("userId") String userId) {
        return baseMapper.getList(userId);
    }

    @Override
    public List<Map<String, Object>> getpsname(@Param("whName") String whName, @Param("department") String department) {
        return baseMapper.getpsname(whName, department);
    }

    @Override
    public wareAppscanModel getOne(@Param("id") String id) {
        return baseMapper.getOne(id);
    }


}