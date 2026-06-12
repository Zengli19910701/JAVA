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
import com.example.demo.check.entity.CheckItem;
import com.example.demo.check.entity.InspectionStandard;
import com.example.demo.check.model.CheckItemModel;
import com.example.demo.check.service.CheckItemService;
import com.example.demo.check.service.InspectionStandardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/checkItem")
public class CheckItemController extends BaseController {
    @Autowired
    private CheckItemService checkItemService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;
    @Autowired
    private InspectionStandardService inspectionStandardService;

    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        QueryWrapper<BasInventoryCategory> queryWrapper = new QueryWrapper<BasInventoryCategory>()
                .eq("hide_flag", "0")
                .orderByAsc("sort_path", "category_name");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(queryWrapper);
        List<InventoryCategoryTreeModel> list = FindsInventoryCategoryChildrenUtil.wrapTreeDataToTreeList(ist);
        return R.ok().put("list", list);
    }

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(name = "current", defaultValue = "1") Integer current,
                  @RequestParam(name = "size", defaultValue = "10") Integer size,
                  @RequestParam(name = "search") String search,
                  @RequestParam(name = "firstDataId") String firstDataId) {

        //查询子节点的ID 并形成list
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);
        Page<CheckItemModel> page = new Page<>(current, size);
        IPage<CheckItemModel> pageMap = checkItemService.queryCheckItemList(page, idList, search);
        return R.ok().put("page", pageMap);
    }


    @RequestMapping(value = "/getCheckItemInfo/{id}", method = RequestMethod.GET)
    public R getCheckItemInfo(@PathVariable("id") String id) {
        CheckItemModel checkItem = checkItemService.getCheckItemInfo(id);
        return R.ok().put("instance", checkItem);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        CheckItem checkItem = checkItemService.getById(id);
        return R.ok().put("instance", checkItem);
    }


    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody CheckItem instance) {
        List<CheckItem> list = checkItemService.list(new QueryWrapper<CheckItem>()
                .eq("check_item_name", instance.getCheckItemName()));

        if (list.size() > 0) {
            return R.error("保存失败 存在相同的检验项");
        } else {
            checkItemService.save(instance);
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
    }


    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody CheckItem instance) {
        List<CheckItem> list = checkItemService.list(new QueryWrapper<CheckItem>()
                .eq("check_item_name", instance.getCheckItemName())
                .ne("id",instance.getId()));

        List<InspectionStandard> list1 = inspectionStandardService.list(
                new QueryWrapper<InspectionStandard>().eq("check_item_id", instance.getId()));

        if (list.size() > 0) {
            return R.error("保存失败 存在相同的检验项");
        } else if (list1.size() > 0) {
            return R.error("当前检验项已有应用 不可修改");
        } else {
            checkItemService.updateById(instance);
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
    }


    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        boolean canDelete = true;
        for (String dou : idList) {
            List<InspectionStandard> list = inspectionStandardService.list(
                    new QueryWrapper<InspectionStandard>().eq("check_item_id", dou));
            if (list.size() > 0) {
                canDelete = false;
            }
        }

        if (canDelete) {
            checkItemService.removeByIds(idList);
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        } else {
            return R.error("该检验项下有关联信息 不可删除");
        }
    }
}