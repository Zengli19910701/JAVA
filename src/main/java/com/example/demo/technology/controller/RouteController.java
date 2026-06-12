package com.example.demo.technology.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.technology.model.RouteInfosModel;
import com.example.demo.technology.model.RouteModel;
import com.example.demo.technology.service.RouteInfosService;
import com.example.demo.technology.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/route")
public class RouteController {

    @Autowired
    private RouteService routeSvr;

    @Autowired
    private RouteInfosService routeInfosSvr;

    //获取工艺路线列表
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) {

        Page<RouteModel> page = new Page<>(current, size);
        IPage<RouteModel> pageList=null;
        pageList = routeSvr.getRouteList(page,search);
        return R.ok().put("page", pageList);
    }

    //获取单个工艺路线子项工序列表
    @RequestMapping(value = "/getInfos",method = RequestMethod.GET)
    public R getInfosList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "12") Integer size,
                  @RequestParam(value = "search") String search,
                          @RequestParam(value = "routenum") String routenum) {
        Page<RouteInfosModel> page = new Page<>(current, size);
        IPage<RouteInfosModel> pageList=null;
        pageList = routeInfosSvr.getRouteInfosList(page,search,routenum);
        return R.ok().put("page", pageList);
    }
}
