package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.StAgvPosition;
import com.example.demo.storage.entity.StappStoremanage;
import com.example.demo.storage.model.intelligencOutModel;
import com.example.demo.storage.model.mmSerchModel;
import com.example.demo.storage.model.wareAppscanModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface wareAppscanService extends IBaseService<StappStoremanage> {

    List<wareAppscanModel> getList(@Param("userId") String userId);

    List<Map<String, Object>> getpsname(@Param("whName") String whName, @Param("department") String department);

    wareAppscanModel getOne(@Param("id") String id);


}