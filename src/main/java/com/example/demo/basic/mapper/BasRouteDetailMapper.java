package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.model.RouteProcessModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasRouteDetailMapper extends BaseMapper<BasRouteDetail> {

    IPage<RouteProcessModel> queryRouteProcessList(Page<RouteProcessModel> page, @Param("search") String search, @Param("routeId") String routeId);

    int findMaxSequenceByRouteId(@Param("basRouteId") String basDetailId);

    void largeProcessSequenceReduceOne(@Param("routeId") String routeId, @Param("sequence") String sequence);

    void nowProcessSequenceReduceOne(@Param("routeDetailId") String routeDetailId);

    void nowProcessSequencePlusOne(@Param("routeDetailId") String routeDetailId);

    void sideProcessSequenceReduceOne(@Param("routeId") String routeId, @Param("sequence") String sequence);

    void sideProcessSequencePlusOne(@Param("routeId") String routeId, @Param("sequence") String sequence);

    void largeProcessSequencePlusN(@Param("routeId") String routeId, @Param("sequence") String sequence, @Param("num") String num);
}
