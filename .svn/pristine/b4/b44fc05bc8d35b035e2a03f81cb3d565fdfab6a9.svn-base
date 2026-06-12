package com.example.demo.technology.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.Route;
import com.example.demo.technology.mapper.RouteMapper;
import com.example.demo.technology.model.RouteModel;
import com.example.demo.technology.service.RouteService;
import org.springframework.stereotype.Service;

@Service
public class RouteServiceImpl extends BaseServiceImpl<RouteMapper, Route> implements RouteService {
    @Override
    public IPage<RouteModel> getRouteList(Page<RouteModel> page, String search) {
        return baseMapper.getRouteList(page,search);
    }
}
