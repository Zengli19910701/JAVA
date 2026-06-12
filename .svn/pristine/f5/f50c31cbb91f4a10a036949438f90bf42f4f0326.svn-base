package com.example.demo.check.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.check.entity.InspectionStandardItem;
import com.example.demo.check.service.InspectionStandardItemService;
import com.example.demo.technology.entity.TecInspectionBind;
import com.example.demo.technology.service.TecInspectionBindService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/standardItem")
public class InspectionStandardItemController extends BaseController {
    @Autowired
    private InspectionStandardItemService inspectionStandardItemService;
    @Autowired
    private TecInspectionBindService tecInspectionBindService;

//    @AceAuth("根据检验项ID获取检验项列表列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        List<InspectionStandardItem> list = inspectionStandardItemService.queryInspectionStandardItemList(params);
        return R.ok().put("page", list);
    }


    @RequestMapping(value = "addOrUpdateStandardItem",method = RequestMethod.POST)
    public R save(@RequestBody Map<String,Object> params ) {
        String standardId = params.get("standardId").toString();
        List<Object> list = tecInspectionBindService.listObjs(new QueryWrapper<TecInspectionBind>().eq("inspection_standard_id", standardId));
        if (list.size() > 0) {
            return R.error("当前检验标准已有应用 不可修改");
        } else {
            try {
                inspectionStandardItemService.addOrUpdateStandardItem(params);
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            } catch (Exception e) {
                return R.error(e.getMessage());
            }
        }
    }
}