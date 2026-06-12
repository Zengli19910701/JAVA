package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.basic.entity.BasInventory;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.service.SelfmadeService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/selfmade")
public class SelfmadeController extends BaseController {
    @Autowired
    private SelfmadeService selfmadeService;
    @Autowired
    private BasInventoryCategoryService basInventoryCategoryService;

    @RequestMapping(value = "/queryTree", method = RequestMethod.GET)
    public R queryTree() {
        QueryWrapper<BasInventoryCategory> queryWrapper = new QueryWrapper<BasInventoryCategory>()
                .eq("hide_flag", "0")
                .orderByAsc("sort_path", "category_name");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(queryWrapper);
        List<InventoryCategoryTreeModel> list = FindsInventoryCategoryChildrenUtil.wrapTreeDataToTreeList(ist);

        return R.ok().put("list", list);
    }



    //    @AceAuth("获取存货列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String firstDataId = params.get("firstDataId").toString();
        String search = params.get("search").toString();
        //将树的子ID封装成 idList
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
//                .likeRight("SORT_PATH", "B");

        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        System.out.println(ist);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        System.out.println(idList);
        Page<BasInventory> page = new Page<>(current, size);
        List<Integer> selfMadeFlagList = new ArrayList<>();
        selfMadeFlagList.add(0);
        selfMadeFlagList.add(-1);
        QueryWrapper<BasInventory> queryWrapper = new QueryWrapper<BasInventory>()
                .in("is_self_made", selfMadeFlagList)
                .orderByAsc("code")
                .and(StringUtils.isNoneBlank(search), i -> i.like("code", search).or().like("inventory_name", search))
//                只选择所选项的数据
//                .eq(StringUtils.isNotBlank(firstDataId),"category_id",firstDataId)
//                选择所选项的数据及其子数据
                .in("category_id", idList);

        IPage list = selfmadeService.page(page, queryWrapper);
        return R.ok().put("page", list);
    }

    //    @AceAuth("获取单个工序")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        BasInventory basInventory = selfmadeService.getById(id);
        return R.ok().put("instance", basInventory);
    }

    //    @AceAuth("保存工序对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasInventory instance) {
        if (selfmadeService.save(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }


    //    @AceAuth("修改工序对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasInventory instance) {
        if (selfmadeService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }


    //    @AceAuth("删除工序对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasInventory> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        BasInventory basInventory = new BasInventory();
        basInventory.setHideFlag(1);
        if (selfmadeService.update(basInventory, wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}