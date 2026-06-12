package com.example.demo.device.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.device.entity.DeviceType;
import com.example.demo.device.service.DeviceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
@RequestMapping("/deviceType")
public class DeviceTypeController extends BaseController {
    @Autowired
    private DeviceTypeService deviceTypeService;


    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody DeviceType instance) {
        if (deviceTypeService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (deviceTypeService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

//    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
//    public R get(@PathVariable("id") String id) {
//        DeviceType deviceType = deviceTypeService.getById(id);
//        return R.ok().put("instance", deviceType);
//    }


    //    @AceAuth("获取学生列表并分页")
//    @RequestMapping(method = RequestMethod.GET)
//    public R list(@RequestParam Map<String, Object> params) {
//        int current = Integer.parseInt(params.get("current").toString());
//        int size = Integer.parseInt(params.get("size").toString());
//        Page<Student> page = new Page<>(current, size);
//        IPage list = studentService.page(page, new QueryWrapper<>());
//        return R.ok().put("page", list);
//    }



//    @RequestMapping(method = RequestMethod.PUT)
//    public R update(@RequestBody Student instance) {
//        if (studentService.updateById(instance)) {
//            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
//    }


    //    @AceAuth("删除学生对象")
//    @RequestMapping(method = RequestMethod.DELETE)
//    public R delete(@RequestBody String[] ids) {
//        if (studentService.removeByIds(Arrays.asList(ids))) {
//            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
//    }

}