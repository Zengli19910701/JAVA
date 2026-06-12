package com.example.demo.technology.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.model.BasRouteModel;
import com.example.demo.technology.entity.TecRoute;
import com.example.demo.technology.model.RouteMaterialModel;
import com.example.demo.technology.model.TecRouteModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TechnologyMapper extends BaseMapper<TecRoute> {

    List<BasRouteModel> queryRouteListByCategoryId(Map<String, Object> map);

    int totalRoute(Map<String, Object> map);

    int findMaxSequenceByBomNodeId(@Param("bomNodeId") String bomNodeId);

    int findMaxSequenceByTecVersionId(String versionId);

      List<BasRouteDetail> queryProcessIdsByBasRouteId(@Param("basRouteId") String basRouteId);

    void largeProcessSequenceReduceOne(@Param("versionId") String versionId, @Param("sequence") String sequence);

    void largeProcessSequencePlusN(@Param("versionId") String versionId, @Param("sequence") String sequence, @Param("num") String num);

    void nowProcessSequenceReduceOne(@Param("id") String id);

    void sideProcessSequencePlusOne(@Param("versionId") String versionId, @Param("sequence") String sequence);

    void nowProcessSequencePlusOne(@Param("id") String id);

    void sideProcessSequenceReduceOne(@Param("versionId") String versionId, @Param("sequence") String sequence);

    List<RouteMaterialModel> queryRouteMaterialList(@Param("tecRouteId") String tecRouteId);

    IPage<TecRouteModel> queryTecRoutePage(Page<TecRouteModel> page, @Param("versionId") String versionId);

    List<TecRouteModel> queryTecRouteList(@Param("versionId") String versionId);

    IPage<Map<String, Object>> queryMaterialList(@Param("page") Page<Map<String,Object>> page,@Param("versionId") String versionId,@Param("search") String search);
}
