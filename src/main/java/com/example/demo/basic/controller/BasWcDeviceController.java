package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;

import com.example.demo.basic.entity.BasWcDevice;
import com.example.demo.basic.model.BasWcDeviceModel;
import com.example.demo.basic.service.BasWcDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/WcDevice")
public class BasWcDeviceController  extends BaseController {
    @Autowired
    private BasWcDeviceService basWcDeviceService;

    //获取全部信息并分页
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search", required = false) String search) {
        Page<BasWcDeviceModel> page = new Page<>(current, size);
        IPage<BasWcDeviceModel> pageList = basWcDeviceService.queryWcDeviceList(page , search);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("获取单个信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        List<BasWcDeviceModel> basWcDevice = basWcDeviceService.queryWcDeviceByid(id);
        return R.ok().put("instance", basWcDevice);
    }
    //    @AceAuth("获取工作中心下的所有设备")
    @RequestMapping(value = "/getDEV", method = RequestMethod.GET)
    public R getdev(@RequestParam(value = "current", defaultValue = "1") Integer current,
                    @RequestParam(value = "size", defaultValue = "10") Integer size,
                    @RequestParam(value = "wcno", required = false) String wcno) {
        Page<BasWcDeviceModel> page = new Page<>(current, size);
        List<BasWcDeviceModel> basWcDevice = basWcDeviceService.getDevsByWCNO(page ,wcno);
        return R.ok().put("page", basWcDevice);
    }

    //    @AceAuth("新增信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasWcDevice instance) {
        List<Object> BasDevice = basWcDeviceService.listObjs(new QueryWrapper<BasWcDevice>().eq("devnum", instance.getDevnum()));

        if (BasDevice.size() > 0)
        {
            return R.error("设备信息已存在 不可重复添加");
        }
        else
        {
            if (basWcDeviceService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    //    @AceAuth("修改对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasWcDevice instance) {
        if (basWcDeviceService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasWcDevice> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        basWcDeviceService.remove(wrapper);
        if (basWcDeviceService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

}