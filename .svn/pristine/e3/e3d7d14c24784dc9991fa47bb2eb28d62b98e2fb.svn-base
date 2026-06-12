package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.production.entity.ScSection;
import com.example.demo.production.model.ScSectionModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ScSectionMapper extends BaseMapper<ScSection> {
    List<String> querySectionIdListByWorkOrderId(@Param("workOrderId") String workOrderId);

    List<ScSectionModel> querySectionListByWorkOrderId(@Param("workOrderId") String workOrderId);

}
