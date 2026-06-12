package com.example.demo.technology.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.technology.entity.RouteInfos;
import com.example.demo.technology.model.RouteInfosModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RouteInfosMapper extends BaseMapper<RouteInfos> {
    IPage<RouteInfosModel> getRouteInfosList(Page<RouteInfosModel> page,
                                             @Param("search") String search,@Param("routenum") String routenum);
}
