package com.example.demo.technology.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.Route;
import com.example.demo.technology.model.RouteModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RouteService extends IBaseService<Route> {

    IPage<RouteModel> getRouteList(Page<RouteModel> page,String search);
}
