package com.example.demo.production.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.production.entity.ScSection;
import com.example.demo.production.service.ScSectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/scSection")
public class ScSectionController extends BaseController {
    @Autowired
    private ScSectionService scSectionService;

//    @AceAuth("获取单个学生")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ScSection scSection = scSectionService.getById(id);
        return R.ok().put("instance", scSection);
    }


    @RequestMapping(value = "/getByWorkOrderId/{workOrderId}",method = RequestMethod.GET)
    public R getSectionByWorkOrderId(@PathVariable("workOrderId") String workOrderId) {
//        List<ScSection> scSectionList = scSectionService.list(new QueryWrapper<ScSection>().eq("work_order_id", workOrderId));
//        getSectionByWorkOrderId
        return R.ok() ;
    }


////    @AceAuth("保存学生对象")
//    @RequestMapping(method = RequestMethod.POST)
//    public R save(@RequestBody ScSection instance) {
//        if (scSectionService.save(instance)) {
//            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
//    }
//
//
////    @AceAuth("修改学生对象")
//    @RequestMapping(method = RequestMethod.PUT)
//    public R update(@RequestBody ScSection instance) {
//        if (scSectionService.updateById(instance)) {
//            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
//    }
//
//
////    @AceAuth("删除学生对象")
//    @RequestMapping(method = RequestMethod.DELETE)
//    public R delete(@RequestBody String[] ids) {
//        if (scSectionService.removeByIds(Arrays.asList(ids))) {
//            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
//    }
}