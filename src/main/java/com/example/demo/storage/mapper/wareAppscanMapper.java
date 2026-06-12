package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.StAgvPosition;
import com.example.demo.storage.entity.StappStoremanage;
import com.example.demo.storage.model.intelligencOutModel;
import com.example.demo.storage.model.mmSerchModel;
import com.example.demo.storage.model.wareAppscanModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface wareAppscanMapper extends BaseMapper<StappStoremanage> {

    List<wareAppscanModel> getList(@Param("userId") String userId);

    List<Map<String, Object>> getpsname(@Param("whName") String whName, @Param("department") String department);

    wareAppscanModel getOne(@Param("id") String id);


}
