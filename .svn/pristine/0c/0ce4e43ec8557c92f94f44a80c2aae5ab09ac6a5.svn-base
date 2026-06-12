package com.example.demo.BC7500.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.BC7500.model.Bc7500DevOpsPlanModel;
import com.example.demo.BC7500.service.Bc7500DevOpsPlanService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/BC-maintenance")
public class BCMaintainController {
    @Autowired
    private Bc7500DevOpsPlanService bc7500DevOpsPlanService;

    @RequestMapping(value = "/dataList", method = RequestMethod.GET)
    public R getMaintainDataList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                    @RequestParam(value = "size", defaultValue = "18") Integer size,
                                    @RequestParam(value = "stime") String stime,
                                    @RequestParam(value = "etime") String etime) {
        Page<Bc7500DevOpsPlanModel> page = new Page<>(current, size);
        IPage<Bc7500DevOpsPlanModel> pageList = bc7500DevOpsPlanService.getList(page,stime,etime);
        return R.ok().put("page", pageList);
    }
}
