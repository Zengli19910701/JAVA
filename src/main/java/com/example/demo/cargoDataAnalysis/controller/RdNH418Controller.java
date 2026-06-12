package com.example.demo.cargoDataAnalysis.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.cargoDataAnalysis.model.RdNH418Model;
import com.example.demo.cargoDataAnalysis.service.RdNH418Service;
import com.example.demo.superTools.mqtt.Callback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/NH418")
public class RdNH418Controller {
    @Autowired
    private RdNH418Service rd418Svr;

    //请求实时数据
    @RequestMapping(value = "/rtdata", method = RequestMethod.GET)
    public R getRtData() {
        return R.ok().put("realdata",Callback.rdNH418);
    }

    //请求历史数据
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "stime") String stime,
                  @RequestParam(value = "etime") String etime) {
        Page<RdNH418Model> page = new Page<>(current, size);
        IPage<RdNH418Model> pageList = rd418Svr.getRDList(page,stime,etime);
        return R.ok().put("page", pageList);
    }
}
