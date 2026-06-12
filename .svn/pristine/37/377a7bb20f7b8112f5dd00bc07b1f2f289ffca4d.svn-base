package com.example.demo.check.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import com.example.demo.check.entity.InspectionStandard;
import com.example.demo.check.entity.InspectionStandardItem;
import com.example.demo.check.model.InspectionStandardModel;
import com.example.demo.check.service.InspectionStandardItemService;
import com.example.demo.check.service.InspectionStandardService;
import com.example.demo.technology.entity.TecInspectionBind;
import com.example.demo.technology.service.TecInspectionBindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/inspectionStandard")
public class InspectionStandardController extends BaseController {
    @Autowired
    private InspectionStandardService inspectionStandardService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;
    @Autowired
    private InspectionStandardItemService inspectionStandardItemService;
    @Autowired
    TecInspectionBindService tecInspectionBindService;

    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        QueryWrapper<BasInventoryCategory> queryWrapper = new QueryWrapper<BasInventoryCategory>()
                .eq("hide_flag", "0")
                .and(i -> i.likeRight("SORT_PATH", "A")).or(j -> j.likeRight("SORT_PATH", "B"))
                .orderByAsc("sort_path", "category_name");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(queryWrapper);
        List<InventoryCategoryTreeModel> list = FindsInventoryCategoryChildrenUtil.wrapTreeDataToTreeList(ist);

        return R.ok().put("list", list);
    }

    /**
     * 检验标准列表
     */
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "firstDataId") String firstDataId,
                  @RequestParam(value = "inspectionFlag", required = false) String inspectionFlag,
                  @RequestParam(value = "search") String search) {
        //查询子节点的ID 并形成list
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        System.out.println(inspectionFlag);

        List<String> inspectionFlagList = new ArrayList<>();
        if (inspectionFlag == null || inspectionFlag == "") {
            inspectionFlagList = null;
        } else {
            inspectionFlagList = Arrays.asList(inspectionFlag.split(","));
        }


        System.out.println(inspectionFlagList);
        Page<InspectionStandardModel> page = new Page<>(current, size);
        IPage<InspectionStandardModel> pageList = inspectionStandardService.queryInspectionStandardList(page, idList, inspectionFlagList, search);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "/findInspectionStandardInfo/{id}", method = RequestMethod.GET)
    public R findInspectionStandardInfo(@PathVariable("id") String id) {
        InspectionStandardModel inspectionStandard = inspectionStandardService.findInspectionStandardInfo(id);
        return R.ok().put("instance", inspectionStandard);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        InspectionStandard inspectionStandard = inspectionStandardService.getById(id);
        return R.ok().put("instance", inspectionStandard);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody InspectionStandard instance) {
        QueryWrapper<TecInspectionBind> queryWrapper = new QueryWrapper<TecInspectionBind>()
                .eq("inspection_standard_id", instance.getId());
        List<TecInspectionBind> list = tecInspectionBindService.list(queryWrapper);

        if (list.size() == 0) {
            inspectionStandardService.updateById(instance);
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error("检验标准已在应用不可修改");
    }

    @Transactional
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody InspectionStandard instance) {
        instance.setId(UUID.randomUUID().toString());
        InspectionStandardItem inspectionStandardItem = new InspectionStandardItem();
        inspectionStandardItem.setSequence(1);
        inspectionStandardItem.setDescription("是否合格");
        inspectionStandardItem.setCategory("1");
        inspectionStandardItem.setStandId(instance.getId());
        inspectionStandardItemService.save(inspectionStandardItem);
        if (inspectionStandardService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(value = "/addInspectionRecordItem", method = RequestMethod.POST)
    public R addInspectionRecordItem(@RequestBody InspectionStandardItem instance) {
        if (inspectionStandardItemService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    @RequestMapping(value = "updateInspectionRecordItem", method = RequestMethod.PUT)
    public R updateInspectionRecordItem(@RequestBody InspectionStandardItem instance) {
        if (inspectionStandardItemService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<InspectionStandard> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);

        List<Object> list = tecInspectionBindService.listObjs(
                new QueryWrapper<TecInspectionBind>()
                        .in("inspection_standard_id", idList));

        if (list.size() > 0) {
            return R.error("删除失败 检验标准已有应用");
        }

        if (inspectionStandardService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}