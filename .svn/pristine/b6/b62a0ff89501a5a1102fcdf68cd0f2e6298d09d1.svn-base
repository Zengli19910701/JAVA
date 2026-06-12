package com.example.demo.technology.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.RouteInfos;
import com.example.demo.technology.model.RouteInfosModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RouteInfosService extends IBaseService<RouteInfos> {
    IPage<RouteInfosModel> getRouteInfosList(Page<RouteInfosModel> page,  String search,String routenum);
}
