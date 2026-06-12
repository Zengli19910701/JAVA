package com.example.demo.technology.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.model.BasRouteModel;
import com.example.demo.technology.entity.TecRoute;
import com.example.demo.technology.mapper.TechnologyMapper;
import com.example.demo.technology.model.RouteMaterialModel;
import com.example.demo.technology.model.TecRouteModel;
import com.example.demo.technology.service.TechnologyService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TechnologyServiceImpl extends BaseServiceImpl<TechnologyMapper, TecRoute> implements TechnologyService {

    public List<BasRouteModel> queryRouteListByCategoryId(Map<String, Object> map) {
        return baseMapper.queryRouteListByCategoryId(map);
    }

    public int totalRoute(Map<String, Object> map) {
        return baseMapper.totalRoute(map);
    }

    public int findMaxSequenceByBomNodeId(String bomNodeId) {
        return baseMapper.findMaxSequenceByBomNodeId(bomNodeId);
    }

    public int findMaxSequenceByTecVersionId(String versionId) {
        return baseMapper.findMaxSequenceByTecVersionId(versionId);
    }

    public List<BasRouteDetail> queryProcessIdsByBasRouteId(String basRouteId) {
        return baseMapper.queryProcessIdsByBasRouteId(basRouteId);
    }

    public void largeProcessSequenceReduceOne(String versionId, String sequence) {
        baseMapper.largeProcessSequenceReduceOne(versionId, sequence);
    }

    public void largeProcessSequencePlusN(String versionId, String sequence, String num) {
        baseMapper.largeProcessSequencePlusN(versionId, sequence, num);
    }

    public void nowProcessSequenceReduceOne(String id) {
        baseMapper.nowProcessSequenceReduceOne(id);
    }

    public void sideProcessSequencePlusOne(String versionId, String sequence) {
        baseMapper.sideProcessSequencePlusOne(versionId, sequence);
    }

    public void nowProcessSequencePlusOne(String id) {
        baseMapper.nowProcessSequencePlusOne(id);
    }

    public void sideProcessSequenceReduceOne(String bomNodeId, String sequence) {
        baseMapper.sideProcessSequenceReduceOne(bomNodeId, sequence);
    }

    //查找BOM节点下级绑定的材料（与工序同级的材料）
    public List<RouteMaterialModel> queryRouteMaterialList(String tecRouteId) {
        return baseMapper.queryRouteMaterialList(tecRouteId);
    }

    public IPage<TecRouteModel> queryTecRoutePage(Page<TecRouteModel> page, String versionId) {
        return baseMapper.queryTecRoutePage(page, versionId);
    }

    public List<TecRouteModel> queryTecRouteList(String versionId) {
        return baseMapper.queryTecRouteList(versionId);
    }

    public IPage<Map<String, Object>> queryMaterialList(Page<Map<String,Object>> page,String versionId, String search) {
        return baseMapper.queryMaterialList(page,versionId, search);
    }

}