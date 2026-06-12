package com.example.demo.device.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.device.entity.Maintain;
import com.example.demo.device.model.MaintainModel;
import com.example.demo.device.service.MaintainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/maintain")
public class MaintainController extends BaseController {
    @Autowired
    private MaintainService maintainService;

    /**
     * 保养记录列表
     *
     * @param params
     * @return
     */
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "deviceId") String deviceId,
                  @RequestParam(value = "search") String search) {

        Page<MaintainModel> page = new Page<>(current, size);
        IPage<MaintainModel> pageList = maintainService.queryMaintainList(page, deviceId, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Maintain maintain = maintainService.getById(id);
        return R.ok().put("instance", maintain);
    }


}