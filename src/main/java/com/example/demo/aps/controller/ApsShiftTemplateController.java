package com.example.demo.aps.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IFile;
import com.example.demo.aps.entity.ClockingBlock;
import com.example.demo.aps.service.IClockingBlockService;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.aps.service.IApsShiftTemplateService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import com.example.demo.config.service.EncodingRuleService;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.Node;
import com.example.demo.production.entity.Offer;
import com.example.demo.aps.model.ApsShiftTemplateModel;
import com.example.demo.aps.entity.ApsShiftTemplate;
import com.example.demo.production.service.*;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Set;

//import org.apache.poi.hssf.usermodel.HSSFSheet;
//import org.apache.poi.hssf.usermodel.HSSFWorkbook;
//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermod.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@RestController
@RequestMapping("/apsShiftTemplate")
public class ApsShiftTemplateController extends BaseController {
    @Autowired
    private IApsShiftTemplateService iApsShiftTemplateService;
    @Autowired
    private SecurityUtils securityUtils;
    @Autowired
    private IClockingBlockService iClockingBlockService;

    //    @AceAuth("获取工序列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) throws UnsupportedEncodingException {
        String ds=java.net.URLDecoder.decode(search,"UTF-8");
        Page<ApsShiftTemplateModel> page = new Page<>(current, size);
        IPage<ApsShiftTemplateModel> pageList = iApsShiftTemplateService.queryShiftTemplateList(page,search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "findShiftTemplateInfo/{id}", method = RequestMethod.GET)
    public R findShiftTemplateInfo(@PathVariable("id") String id) {
        ApsShiftTemplate apsShiftTemplate = iApsShiftTemplateService.getById(id);
        List<ClockingBlock> list = iClockingBlockService.list(new QueryWrapper<ClockingBlock>().eq("shift_template_id", id).orderByAsc("row_index"));
        return R.ok().put("list", list).put("instance",apsShiftTemplate.getTemplateType());
    }
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ApsShiftTemplate apsShiftTemplate = iApsShiftTemplateService.getById(id);
        List<ClockingBlock> list = iClockingBlockService.list(new QueryWrapper<ClockingBlock>().eq("shift_template_id", id).orderByAsc("row_index"));
        return R.ok().put("instance", apsShiftTemplate).put("list", list);
    }
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody ApsShiftTemplate instance) {

        List<Object> apsShiftTemplate = iApsShiftTemplateService.listObjs(new QueryWrapper<ApsShiftTemplate>().eq("Shift_template_no", instance.getShiftTemplateNo()));
        JSONArray obj= (JSONArray) JSON.parse(instance.getRemark());
        instance.setRemark(null);
        if (apsShiftTemplate.size() > 0) {
            return R.error("工序编码已存在 不可重复使用");
        } else {
            instance.setCreateTime(new Date());
            instance.setCreateUserId(securityUtils.getCurrentUserId());
            instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
            if (iApsShiftTemplateService.save(instance)) {
                obj.forEach(el->{
                    ClockingBlock clockingBlock=new ClockingBlock();
                    clockingBlock.setRowIndex((Integer)((JSONObject) el).get("rowIndex"));
                    clockingBlock.setStartIndex((Integer)((JSONObject) el).get("startIndex"));
                    clockingBlock.setEndIndex((Integer)((JSONObject) el).get("endIndex"));
                    clockingBlock.setStartTime(((JSONObject) el).get("during").toString().split("~")[0]);
                    clockingBlock.setEndTime(((JSONObject) el).get("during").toString().split("~")[1]);
                    clockingBlock.setDuring(((JSONObject) el).get("during").toString());
                    clockingBlock.setShiftTemplateId(instance.getId().toString());
                    iClockingBlockService.save(clockingBlock);
                });
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody ApsShiftTemplate instance) {
        List<Object> apsShiftTemplate = iApsShiftTemplateService.listObjs(new QueryWrapper<ApsShiftTemplate>().eq("Shift_template_no", instance.getShiftTemplateNo()));
        JSONArray obj= (JSONArray) JSON.parse(instance.getRemark());
        instance.setRemark(null);
        if (apsShiftTemplate.size() > 1) {
            return R.error("工序编码已存在 不可重复使用");
        } else if (iApsShiftTemplateService.updateById(instance)) {
            if (obj != null) {
            iClockingBlockService.remove(new QueryWrapper<ClockingBlock>().eq("Shift_template_id", instance.getId().toString()));
            obj.forEach(el -> {
                ClockingBlock clockingBlock = new ClockingBlock();
                clockingBlock.setRowIndex((Integer) ((JSONObject) el).get("rowIndex"));
                clockingBlock.setStartIndex((Integer) ((JSONObject) el).get("startIndex"));
                clockingBlock.setEndIndex((Integer) ((JSONObject) el).get("endIndex"));
                clockingBlock.setDuring(((JSONObject) el).get("during").toString());
                clockingBlock.setShiftTemplateId(instance.getId().toString());
                iClockingBlockService.save(clockingBlock);
            });
        }
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String apsShiftTemplateId) {
        if (iApsShiftTemplateService.removeById(apsShiftTemplateId)) {
            iClockingBlockService.remove(new QueryWrapper<ClockingBlock>().eq("Shift_template_id", apsShiftTemplateId));
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}