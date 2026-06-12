package com.example.demo.storage_a.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.storage.entity.InStorage;
import com.example.demo.storage_a.entity.A_InStorage;
import com.example.demo.storage_a.service.A_InStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inStorage_a")
public class A_InStorageController extends BaseController {
    @Autowired
    private A_InStorageService a_inStorageService;

    //    @AceAuth("入库单列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        Map<String, Object> pageMap = a_inStorageService.queryInStorageList(params);
        return R.ok().put("page", pageMap);
    }


    @RequestMapping(value = "queryInStorageDetailByInStorageId",method = RequestMethod.GET)
    public R queryInStorageDetailByInStorageId(@RequestParam Map<String, Object> params) {
        Map<String, Object> pageMap = a_inStorageService.queryInStorageDetailByInStorageId(params);
        return R.ok().put("page", pageMap);
    }



    //        @AceAuth("获取单个工序")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        A_InStorage a_inStorage = a_inStorageService.getById(id);
        return R.ok().put("instance", a_inStorage);
    }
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