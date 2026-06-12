package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasInventory;
import com.example.demo.basic.model.BasInventoryModel;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.service.BasInventoryService;
import com.example.demo.config.service.EncodingRuleService;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/basInventory")
public class BasInventoryController extends BaseController {
    @Autowired
    private BasInventoryService basInventoryService;
    @Autowired
    private EncodingRuleService encodingRuleService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;
    @Autowired
    private BOMService bomService;
    @Autowired
    private ErpOrderService erpOrderService;
    @Autowired
    private SecurityUtils securityUtils;

    /**
     * 存货档案分类树数据
     *
     * @return
     */
    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        List<InventoryCategoryTreeModel> list = basInventoryService.queryTree();
        return R.ok().put("list", list);
    }


    /**
     * 存货档案 (分页）
     *
     * @param current
     * @param size
     * @param firstDataId
     * @param isSelfMade
     * @param search
     * @return
     */
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "firstDataId") String firstDataId,
                  @RequestParam(value = "isSelfMade", required = false) Integer isSelfMade,
                  @RequestParam(value = "search", required = false) String search) {
        Page<BasInventoryModel> page = new Page<>(current, size);
        IPage<BasInventoryModel> pageList = basInventoryService.queryInventoryList(page, firstDataId, isSelfMade, search);
        return R.ok().put("page", pageList);
    }

    /**
     * 存货档案（不分页）
     *
     * @param firstDataId
     * @param isSelfMade
     * @param search
     * @return
     */
    @RequestMapping(value = "queryAllInventory", method = RequestMethod.GET)
    public R queryProductList(
            @RequestParam(value = "firstDataId") String firstDataId,
            @RequestParam(value = "isSelfMade", required = false) Integer isSelfMade,
            @RequestParam(value = "search", required = false) String search) {
        List<BasInventoryModel> list = basInventoryService.queryAllInventory(firstDataId, isSelfMade, search);
        return R.ok().put("list", list);
    }

    //    @AceAuth("获取单个工序")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasInventory basInventory = basInventoryService.getById(id);
        return R.ok().put("instance", basInventory);
    }

    @Transactional
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasInventory instance) {
        List<Object> basInventories = basInventoryService.listObjs(new QueryWrapper<BasInventory>().eq("code", instance.getCode()));
        if (basInventories.size() > 0) {
            return R.error("存货编码已存在 不可重复使用");
        } else {
            instance.setCreateTime(new Date());
            instance.setCreateUserId(securityUtils.getCurrentUserId());
            instance.setCreateUserName(securityUtils.getCurrentUser().getRealName());
            if (basInventoryService.save(instance)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            } else {
                return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
            }
        }
    }


    //    @AceAuth("修改工序对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasInventory instance) {
        List<Object> boms = bomService.listObjs(new QueryWrapper<BOM>().eq("inventory_id", instance.getId()));
        List<Object> erpOrders = erpOrderService.listObjs(new QueryWrapper<ErpOrder>().eq("inventory_id", instance.getId()));

        if (boms.size() > 0) {
            return R.error("存货信息已在BOM中应用 不可修改");
        } else if (erpOrders.size() > 0) {
            return R.error("存货信息已在订单中应用 不可修改");
        } else if (basInventoryService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    //@AceAuth("删除工序对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        String[] idList = ids;
        boolean canDelete = true;
        for (String dou : idList) {
            List<Object> boms = bomService.listObjs(new QueryWrapper<BOM>().eq("inventory_id", dou));
            List<Object> erpOrders = erpOrderService.listObjs(new QueryWrapper<ErpOrder>().eq("inventory_id", dou));

            if (boms.size() > 0) {
                canDelete = false;
            } else if (erpOrders.size() > 0) {
                canDelete = false;
            }
        }

        if (canDelete == true) {
            basInventoryService.removeByIds(Arrays.asList(ids));
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        } else {
            return R.error("不可删除 存货已有引用");
        }
    }
}