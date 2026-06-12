package com.example.demo.technology.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.technology.entity.TecInspectionBind;
import com.example.demo.technology.model.TecInspectionModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TecInspectionBindMapper extends BaseMapper<TecInspectionBind> {
    List<TecInspectionModel> queryInspectionStandardByTecRouteId(@Param("tecRouteId") String tecRouteId);
}
