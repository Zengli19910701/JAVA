package com.example.demo.device.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasTestgroup;
import com.example.demo.device.entity.Inspection;
import com.example.demo.device.model.InspectionModel;
import com.example.demo.device.service.InspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/inspection")
public class InspectionController extends BaseController {
    @Autowired
    private InspectionService inspectionService;

    @Autowired
    private SecurityUtils securityUtils;
    /**
     * 巡检信息列表
     */
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "deviceId") String deviceId,
                  @RequestParam(value = "search") String search) {
        Page<InspectionModel> page = new Page<>(current, size);
        IPage<InspectionModel> pageList = inspectionService.queryInspectionList(page, deviceId, search);
        return R.ok().put("page", pageList);
    }


    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        Inspection inspection = inspectionService.getById(id);
        return R.ok().put("instance", inspection);
    }

    @AceAuth("新增巡检记录")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody Inspection instance) {

        List<Object> inspection = inspectionService.listObjs(new QueryWrapper<Inspection>().eq("device_id", instance.getDeviceId()));
        if (inspection.size() > 0)
        {
            return R.error("巡检记录编码已存在 不可重复使用");
        }
        else
        {
            if (inspectionService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    @AceAuth("修改巡检记录")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody Inspection instance)
    {
        if (inspectionService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @AceAuth("删除巡检记录")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Inspection> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        inspectionService.remove(wrapper);
        if (inspectionService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}