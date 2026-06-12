package com.example.demo.storage_a.controller;

import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.NowStorageModel;
import com.example.demo.storage.service.NowStorageService;
import com.example.demo.storage_a.service.A_NowStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/nowStorage_a")
public class A_NowStorageController extends BaseController {
    @Autowired
    private A_NowStorageService a_nowStorageService;

    /**
     * 总库存量列表
     *
     * @param params
     * @return
     */
    //    @AceAuth("获取学生列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        Map<String, Object> pageMap = a_nowStorageService.queryNowStorageList(params);
        return R.ok().put("page", pageMap);
    }

    /**
     * 库存详情列表
     *
     * @param params
     * @return
     */
    //    @AceAuth("获取学生列表并分页")
    @RequestMapping(value = "nowStorageDetail", method = RequestMethod.GET)
    public R nowStorageDetailList(@RequestParam Map<String, Object> params) {
        Map<String, Object> pageMap = a_nowStorageService.findNowStorageDetailListByInventoryId(params);
        return R.ok().put("page", pageMap);
    }


}