package com.example.demo.cargoDataAnalysis.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.cargoDataAnalysis.model.RdNH423Model;
import com.example.demo.cargoDataAnalysis.service.RdNH423Service;
import com.example.demo.superTools.mqtt.Callback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/NH423")
public class RdNH423Controller {

    @Autowired
    private RdNH423Service rd423Svr;

    //访问"/NH424/rtdata"请求实时数据
    @RequestMapping(value = "/rtdata", method = RequestMethod.GET)
    public R getRtData() {
        return R.ok().put("realdata",Callback.rdNH423);
    }

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "stime") String stime,
                  @RequestParam(value = "etime") String etime) {
        Page<RdNH423Model> page = new Page<>(current, size);
        IPage<RdNH423Model> pageList = rd423Svr.getRDList(page,stime,etime);
        return R.ok().put("page", pageList);
    }
}
