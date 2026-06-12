package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.model.RouteProcessModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasRouteDetailService extends IBaseService<BasRouteDetail> {
    //查询工艺路线绑定的工序信息
    IPage<RouteProcessModel> queryRouteProcessList(Page<RouteProcessModel> page, String search, String routeId);

    //通过工艺路线ID 查询此条路线的最大工序编号
    int findMaxSequenceByRouteId(String basDetailId);

    //删除工序中，比它大的序号都减一  （工序上移动）
    void largeProcessSequenceReduceOne(String routeId, String sequence);

    //两个组合工序下移 下面工序上移动
    void nowProcessSequenceReduceOne(String routeDetailId);

    void sideProcessSequencePlusOne(String routeId, String sequence);

    //两个组合工序上移 上面工序下移动
    void nowProcessSequencePlusOne(String routeDetailId);

    void sideProcessSequenceReduceOne(String routeId, String sequence);

    //插入用 工序后移动 num 个值
    void largeProcessSequencePlusN(String routeId, String sequence, String num);


}
