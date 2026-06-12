package com.example.demo.station.controller;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.hourQueryModel;
import com.example.demo.station.service.IhourQueryService;
import com.example.demo.storage.service.ImaterialInService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hourQuery")
@Slf4j

public class hourQueryController extends BaseController {

    @Autowired
    private IhourQueryService hourQueryService;
    @Autowired
    private ImaterialInService materialInService;

    //分页查询任务
    @RequestMapping(method = RequestMethod.GET)
    public R getAllInfoList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                            @RequestParam(value = "size", defaultValue = "10") Integer size,
                            @RequestParam(value = "fsearchModel", defaultValue = "") String searchModel1) {
        FSearchModel fsearchModel = JSONObject.parseObject(searchModel1, FSearchModel.class);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        fsearchModel.setStartNum(startNum);
        fsearchModel.setEndNum(endNum);
        String start = fsearchModel.getFbDateBegin();
        if (start.length() == 0)
            start = hourQueryService.starttime();
        else
            start = start + " 00:00:00";
        String end = fsearchModel.getFbDateEnd();
        if (end.length() == 0)
            end = materialInService.getnow();
        else
            end = end + " 00:00:00";
        fsearchModel.setFbDateBegin(start);
        fsearchModel.setFbDateEnd(end);

        List<hourQueryModel> allInfoList = hourQueryService.getAllInfoList(fsearchModel);
        int total = hourQueryService.getTotal(fsearchModel);
        String hour = hourQueryService.getSumhour(fsearchModel);
        if (hour == null)
            hour = "0";

        Map<String, Object> map = new HashMap<>();
        map.put("allInfoList", allInfoList);
        map.put("total", total);
        map.put("hour", hour);
        return R.ok().put("map", map);
    }

}
