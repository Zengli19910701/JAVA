package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasInventory;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.service.BasInventoryService;
import com.example.demo.config.entity.EncodingRule;
import com.example.demo.config.service.EncodingRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/inventoryCategory")
public class InventoryCategoryController extends BaseController {
    @Autowired
    private BasInventoryCategoryService inventoryCategoryService;
    @Autowired
    private EncodingRuleService encodingRuleService;
    @Autowired
    protected SecurityUtils securityUtils;
    @Autowired
    private BasInventoryService basInventoryService;

    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<InventoryCategoryTreeModel> list = inventoryCategoryService.queryTree();
        return R.ok().put("list", list);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasInventoryCategory basInventoryCategory = inventoryCategoryService.getById(id);
        return R.ok().put("instance", basInventoryCategory);
    }

    @Transactional
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasInventoryCategory instance) {
        instance.setId(UUID.randomUUID().toString());
        instance.setCreateUserId(securityUtils.getCurrentUserId());
        instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        instance.setCreateTime(new Date());

        List<BasInventoryCategory> list = inventoryCategoryService.list(new QueryWrapper<BasInventoryCategory>()
                .eq("sort_path", instance.getSortPath()));
        if (list.size() > 0) {
            return R.error("保存失败 存在相同的分类树路径");
        } else {
            inventoryCategoryService.save(instance);
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
    }

    @Transactional
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasInventoryCategory instance) {
        instance.setCreateTime(new Date());
        instance.setCreateUserId(securityUtils.getCurrentUserId());
        instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        instance.setCreateTime(new Date());

        List<BasInventoryCategory> list = inventoryCategoryService.list(new QueryWrapper<BasInventoryCategory>()
                .eq("sort_path", instance.getSortPath())
                .ne("id",instance.getId()));
        if (list.size() > 0) {
            return R.error("保存失败 存在相同的分类树路径");
        } else {
            inventoryCategoryService.updateById(instance);
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
    }

    @RequestMapping(value = "/queryChildIdList", method = RequestMethod.GET)
    public R queryChildIdList(@RequestParam Map<String, Object> params) {
        System.out.println(params);
        List<String> ids = inventoryCategoryService.queryChildIdList(params.get("id").toString());
        return R.ok().put("childIdList", ids);
    }

    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String id) {

        List<String> ids = inventoryCategoryService.queryChildIdList(id);
        Integer num = 0;
        for (String id1 : ids) {
            QueryWrapper<BasInventory> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("category_id", id1);
            List<BasInventory> inventoryList = basInventoryService.list(queryWrapper);
            num += inventoryList.size();
            if (num > 0) {
                break;
            }
        }
        if (ids.size() > 1) {
            return R.error("该分类下有子分类 请先删除子分类");
        } else if (num > 0) {
            return R.error("该分类下有存货信息 不可删除");
        } else {
            inventoryCategoryService.removeById(id);
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
    }

}