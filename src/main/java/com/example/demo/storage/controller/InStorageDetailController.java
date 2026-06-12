package com.example.demo.storage.controller;

import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.FlowInstance;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.storage.entity.InStorageDetail;
import com.example.demo.storage.model.InStorageDetailListModel;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.service.InStorageDetailService;
import com.example.demo.storage.service.NowStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/inStorageDetail")
public class InStorageDetailController extends BaseController {
    @Autowired
    private InStorageDetailService inStorageDetailService;
    @Autowired
    BpmManager bpmManager;
    @Autowired
    protected SecurityUtils securityUtils;
    @Autowired
    private NowStorageService nowStorageService;

    //    @AceAuth("获取学生列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        String search = params.get("search").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size+1;
        Integer endNum = current * size;

        Map<String,Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        map.put("search", search);
        List<InStorageDetailListModel> records = inStorageDetailService.queryInStorageDetailList(map);
        Integer totalCount = inStorageDetailService.totalInStorageDetail(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return R.ok().put("page", pageMap);
    }

    @Transactional
    @RequestMapping(value = "/update",method=RequestMethod.POST)
    public R save(@RequestBody InStorageDetail inStorageDetail){
        inStorageDetail.setFlowCodeId(inStorageDetail.getFlowCodeId());
        inStorageDetail.setFlowCode("CountChange");
        inStorageDetail.setCreateTime(new Date());
        inStorageDetail.setCreateUserId(securityUtils.getCurrentUserId());
        inStorageDetail.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        System.out.println("142454545"+inStorageDetail);
        String iDD = inStorageDetail.getId();
        Integer amountOfStock = inStorageDetail.getQuantity();
           FlowInstance countChange = bpmManager.createFlowInstanceByCode("CountChange",inStorageDetail.getFlowCodeId());
           if(countChange.getId().length()>0) {
               inStorageDetailService.updateById(inStorageDetail);
               nowStorageService.updateNo(amountOfStock,iDD);
           }
         return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        InStorageDetailModel inStorageDetailModelList = inStorageDetailService.GetInstorageDetail(id);
        return R.ok().put("instorageDetail", inStorageDetailModelList);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody InStorageDetail inStorageDetail) {
        if (inStorageDetailService.updateById(inStorageDetail)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }
}