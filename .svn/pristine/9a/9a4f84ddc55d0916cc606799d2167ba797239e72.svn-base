package com.example.demo.device.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.device.entity.DeviceCategory;
import com.example.demo.device.model.DeviceCategoryTreeModel;
import com.example.demo.device.service.DeviceCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/deviceCategory")
public class DeviceCategoryController extends BaseController {
    @Autowired
    private DeviceCategoryService deviceCategoryService;


    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<DeviceCategoryTreeModel> list = deviceCategoryService.queryTree();
        return R.ok().put("list", list);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        DeviceCategory deviceCategory = deviceCategoryService.getById(id);
        return R.ok().put("instance", deviceCategory);
    }

    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody DeviceCategory instance) {
        if (deviceCategoryService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody DeviceCategory instance) {
        if (deviceCategoryService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(value = "/queryChildIdList",method = RequestMethod.GET)
    public R queryChildIdList(@RequestParam Map<String, Object> params) {
        System.out.println(params);
        List<String> ids = deviceCategoryService.queryChildIdList(params.get("id").toString());
        return R.ok().put("childIdList", ids);
    }


}