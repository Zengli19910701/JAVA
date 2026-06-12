package com.example.demo.technology.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.model.BasRouteModel;
import com.example.demo.technology.entity.TecRoute;
import com.example.demo.technology.model.RouteMaterialModel;
import com.example.demo.technology.model.TecRouteModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface TechnologyService extends IBaseService<TecRoute> {
    //通过类别ID 查询类别下的所有工艺路线
    List<BasRouteModel> queryRouteListByCategoryId(Map<String, Object> map);
    //所选节点下的工艺路线数量
    int totalRoute(Map<String, Object> map);
    //查找当前插入节点下的最大sequence
    int findMaxSequenceByBomNodeId(String bomNodeId);
    //查找公益路线下的最大sequence
    int findMaxSequenceByTecVersionId(String versionId);
    //查找  基础工艺中的 工序 ID  用于复制数据
    List<BasRouteDetail> queryProcessIdsByBasRouteId(String basRouteId);
    //删除工序中，比它大的序号都减一  （工序上移动）
    void largeProcessSequenceReduceOne(String bomNodeId, String sequence);
    //插入用 工序后移动 num 个值
    void largeProcessSequencePlusN(String versionId, String sequence,String num);
    //两个组合工序下移 下面工序上移动
    void nowProcessSequenceReduceOne(String id);
    void sideProcessSequencePlusOne(String bomNodeId, String sequence);

    //两个组合工序上移 上面工序下移动
    void nowProcessSequencePlusOne(String id);
    void sideProcessSequenceReduceOne(String versionId, String sequence);

    //查找BOM节点下级绑定的材料（与工序同级的材料）
    List<RouteMaterialModel> queryRouteMaterialList(String tecRouteId);

    IPage<TecRouteModel> queryTecRoutePage(Page<TecRouteModel> page, String versionId);

    List<TecRouteModel> queryTecRouteList(String bonNodeId);

    IPage<Map<String, Object>> queryMaterialList(Page<Map<String,Object>> page,String versionId,String search);

}