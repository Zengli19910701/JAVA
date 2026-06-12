package com.example.demo.LPG3300.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.LPG3300.model.Lpg3300devOpsPlanModel;
import com.example.demo.LPG3300.service.Lpg3300devOpsPlanService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/maintenance")
public class LPGMaintainController {

    @Autowired
    private Lpg3300devOpsPlanService lpg3300devOpsPlanService;

    @RequestMapping(value = "/dataList", method = RequestMethod.GET)
    public R getMaintainDataList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                    @RequestParam(value = "size", defaultValue = "18") Integer size,
                                    @RequestParam(value = "stime") String stime,
                                    @RequestParam(value = "etime") String etime) {
        Page<Lpg3300devOpsPlanModel> page = new Page<>(current, size);
        IPage<Lpg3300devOpsPlanModel> pageList = lpg3300devOpsPlanService.getList(page,stime,etime);
        return R.ok().put("page", pageList);
    }
}
