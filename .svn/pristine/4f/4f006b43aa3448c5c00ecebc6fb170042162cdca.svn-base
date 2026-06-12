package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.mapper.BasRouteDetailMapper;
import com.example.demo.basic.model.RouteProcessModel;
import com.example.demo.basic.service.BasRouteDetailService;
import org.springframework.stereotype.Service;


@Service
public class BasRouteDetaliServiceImpl extends BaseServiceImpl<BasRouteDetailMapper, BasRouteDetail> implements BasRouteDetailService {
    public IPage<RouteProcessModel> queryRouteProcessList(Page<RouteProcessModel> page, String search, String routeId) {
        return baseMapper.queryRouteProcessList(page, search, routeId);
    }

    public int findMaxSequenceByRouteId(String basDetailId) {
        return baseMapper.findMaxSequenceByRouteId(basDetailId);
    }

    public void largeProcessSequenceReduceOne(String routeId, String sequence) {
        baseMapper.largeProcessSequenceReduceOne(routeId, sequence);
    }

    public void nowProcessSequenceReduceOne(String routeDetailId) {
        baseMapper.nowProcessSequenceReduceOne(routeDetailId);
    }

    public void nowProcessSequencePlusOne(String routeDetailId) {
        baseMapper.nowProcessSequencePlusOne(routeDetailId);
    }

    public void sideProcessSequenceReduceOne(String routeId, String sequence) {
        baseMapper.sideProcessSequenceReduceOne(routeId, sequence);
    }

    public void sideProcessSequencePlusOne(String routeId, String sequence) {
        baseMapper.sideProcessSequencePlusOne(routeId, sequence);
    }

    public void largeProcessSequencePlusN(String routeId, String sequence, String num) {
        baseMapper.largeProcessSequencePlusN(routeId, sequence, num);
    }
}
