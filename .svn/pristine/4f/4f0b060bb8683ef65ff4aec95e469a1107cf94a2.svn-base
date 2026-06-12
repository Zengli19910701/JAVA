package com.example.demo.technology.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.RouteInfos;
import com.example.demo.technology.mapper.RouteInfosMapper;
import com.example.demo.technology.model.RouteInfosModel;
import com.example.demo.technology.service.RouteInfosService;
import org.springframework.stereotype.Service;

@Service
public class RouteInfosServiceImpl extends BaseServiceImpl<RouteInfosMapper, RouteInfos> implements RouteInfosService {
    @Override
    public IPage<RouteInfosModel> getRouteInfosList(Page<RouteInfosModel> page, String search,String routenum) {
        return baseMapper.getRouteInfosList(page,search,routenum);
    }
}
