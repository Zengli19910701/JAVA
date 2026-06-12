package com.example.demo.storage.controller;

import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.FlowInstance;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.storage.entity.OutStorageDetail;
import com.example.demo.storage.model.InStorageDetailListModel;
import com.example.demo.storage.model.OutStorageDetailListModel;
import com.example.demo.storage.model.OutStorageDetailModel;
import com.example.demo.storage.service.InStorageDetailService;
import com.example.demo.storage.service.NowStorageService;
import com.example.demo.storage.service.OutStorageDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/outStorageDetail")
public class OutStorageDetailController extends BaseController {
    @Autowired
    private OutStorageDetailService outStorageDetailService;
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
        List<OutStorageDetailListModel> records = outStorageDetailService.queryOutStorageDetailList(map);
        Integer totalCount = outStorageDetailService.totalOutStorageDetail(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return R.ok().put("page", pageMap);
    }

    @Transactional
    @RequestMapping(value = "/update",method=RequestMethod.POST)
    public R save(@RequestBody OutStorageDetail outStorageDetail){
        outStorageDetail.setFlowCodeId(outStorageDetail.getFlowCodeId());
        outStorageDetail.setFlowCode("CountChange1");
        outStorageDetail.setCreateTime(new Date());
        outStorageDetail.setCreateUserId(securityUtils.getCurrentUserId());
        outStorageDetail.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        String id = outStorageDetail.getId();
        Integer number = outStorageDetail.getNum();
        if(number == null ){
            number = outStorageDetail.getOutNum();
        }else{
            number = outStorageDetail.getNum();
        }
        Integer amountOfStock = outStorageDetail.getOutNum();
        String instorageDetailId = outStorageDetailService.selectInstorageId(id);
        Integer Stock = nowStorageService.selectStock(instorageDetailId);
        Integer total = Stock+number;
        FlowInstance countChange1 = bpmManager.createFlowInstanceByCode("CountChange1",outStorageDetail.getFlowCodeId());
        if(countChange1.getId().length()>0){
            outStorageDetailService.updateById(outStorageDetail);
            if(total >= amountOfStock ){
                Integer ending = total-amountOfStock;
                nowStorageService.updateNo(ending,instorageDetailId);
            }else if(total < amountOfStock){
                return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
            }
        }
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        OutStorageDetailModel outStorageDetail = outStorageDetailService.GetOutstorageDetail(id);
        return R.ok().put("outStorageDetail", outStorageDetail);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody OutStorageDetail outStorageDetail) {
        if (outStorageDetailService.updateById(outStorageDetail)) {
             return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
             return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }
}