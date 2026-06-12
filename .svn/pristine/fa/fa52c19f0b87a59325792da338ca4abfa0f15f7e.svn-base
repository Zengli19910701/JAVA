package com.example.demo.check.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.check.entity.InspectionSheet;
import com.example.demo.check.entity.InspectionSheetItem;
import com.example.demo.check.service.InspectionSheetItemService;
import com.example.demo.check.service.InspectionSheetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/inspectionSheet")
public class InspectionSheetController extends BaseController {
    @Autowired
    private InspectionSheetService inspectionSheetService;
    @Autowired
    private InspectionSheetItemService inspectionStandardItemService;

    @RequestMapping(value = "queryInspectionSheetList", method = RequestMethod.GET)
    public R queryInspectionSheetList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                      @RequestParam(value = "size", defaultValue = "10") Integer size,
                                      @RequestParam(value = "search") String search) {
        Page<InspectionSheet> page = new Page<>(current, size);
        IPage pageList = inspectionSheetService.queryInspectionSheetList(page, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "queryInspectionSheetItemList/{id}", method = RequestMethod.GET)
    public R queryInspectionSheetItemList(@PathVariable String id) {
        List<InspectionSheetItem> list = inspectionStandardItemService.list(
                new QueryWrapper<InspectionSheetItem>().eq("sheet_id", id)
        );
        return R.ok().put("list", list);
    }

}