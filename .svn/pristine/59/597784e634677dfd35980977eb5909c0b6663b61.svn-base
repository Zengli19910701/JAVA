package com.example.demo.technology.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.technology.entity.Route;
import com.example.demo.technology.model.RouteModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RouteMapper extends BaseMapper<Route> {
    IPage<RouteModel> getRouteList(Page<RouteModel> page, @Param("search") String search);
}
