package com.example.demo.storage_a.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage_a.entity.A_StorageCheck;
import com.example.demo.storage_a.service.A_InStorageService;
import com.example.demo.storage_a.service.A_StorageCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/storageCheck_a")
public class A_StorageCheckController extends BaseController {
    @Autowired
    private A_StorageCheckService a_storageCheckService;

    //    @AceAuth("入库单列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        Map<String, Object> pageMap = a_storageCheckService.queryStorageCheckList(params);
        return R.ok().put("page", pageMap);
    }


    @RequestMapping(value = "queryStorageCheckDetailByStorageCheckId",method = RequestMethod.GET)
    public R queryStorageCheckDetailByStorageCheckId(@RequestParam Map<String, Object> params) {
        Map<String, Object> pageMap = a_storageCheckService.queryStorageCheckDetailByStorageCheckId(params);
        return R.ok().put("page", pageMap);
    }

//    //        @AceAuth("获取单个工序")
//    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
//    public R get(@PathVariable("id") String id) {
//        BasProcess basProcess = basProcessService.getById(id);
//        return R.ok().put("instance", basProcess);
//    }
//
//    //    @AceAuth("保存工序对象")
//    @RequestMapping(method = RequestMethod.POST)
//    public R save(@RequestBody BasProcess instance) {
//        if (basProcessService.save(instance)) {
//            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
//    }
//
//
//    //    @AceAuth("修改工序对象")
//    @RequestMapping(method = RequestMethod.PUT)
//    public R update(@RequestBody BasProcess instance) {
//        if (basProcessService.updateById(instance)) {
//            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
//    }
//
//
//    //    @AceAuth("删除工序对象")
//    @RequestMapping(method = RequestMethod.DELETE)
//    public R delete(@RequestBody String[] ids) {
//        if (basProcessService.removeByIds(Arrays.asList(ids))) {
//            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
//        }
//        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
//    }
}