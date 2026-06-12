package com.example.demo.storage.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.model.BasProjectModel;
import com.example.demo.storage.model.NowStorageDetailModel;
import com.example.demo.storage.model.NowStorageModel;
import com.example.demo.storage.service.NowStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/nowStorage")
public class NowStorageController extends BaseController {
    @Autowired
    private NowStorageService nowStorageService;

    /**
     * 总库存量列表
     */
    //    @AceAuth("获取库存信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        Page<NowStorageModel> page = new Page<>(current, size);
        IPage<NowStorageModel> pageList = nowStorageService.queryNowStorageList(page, search);
        return R.ok().put("page", pageList);
    }

    /**
     * 库存详情列表
     * @param params
     * @return
     */
    @RequestMapping(value = "nowStorageDetail",method = RequestMethod.GET)
    public R nowStorageDetailList(@RequestParam Map<String, Object> params) {
        String inventoryId = params.get("inventoryId").toString();
        String roomId = params.get("roomId").toString();
        Map<String,Object> map = new HashMap<>();
        map.put("inventoryId", inventoryId);
        map.put("roomId", roomId);
        List<NowStorageDetailModel> records = nowStorageService.findNowStorageDetailListByInventoryId(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        return R.ok().put("page", pageMap);
    }


}