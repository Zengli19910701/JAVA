package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasInventory;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.mapper.BasInventoryMapper;
import com.example.demo.basic.model.BasInventoryModel;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.service.BasInventoryService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BasInventoryServiceImpl extends BaseServiceImpl<BasInventoryMapper, BasInventory> implements BasInventoryService {

    @Autowired
    BasInventoryCategoryService basInventoryCategoryService;

    public List<InventoryCategoryTreeModel> queryTree() {
        List<BasInventoryCategory> ist = baseMapper.queryInventoryCategoryList();
        List<InventoryCategoryTreeModel> list = FindsInventoryCategoryChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }

    public IPage<BasInventoryModel> queryInventoryList(Page<BasInventoryModel> page, String firstDataId, Integer isSelfMade, String search) {
        //将树的子ID封装成 idList
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
//                .and(i -> i.likeRight("sort_path", "A").or().likeRight("sort_path", "C"));
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);
        //查询符合条件的存货档案
        IPage<BasInventoryModel> pageList = baseMapper.queryInventoryList(page, idList, isSelfMade, search);
        return pageList;
    }

    public List<BasInventoryModel> queryAllInventory(String firstDataId, Integer isSelfMade, String search) {
        //将树的子ID封装成 idList
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");
//                .and(i -> i.likeRight("sort_path", "A").or().likeRight("sort_path", "C"));
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);
        //查询符合条件的存货档案
        List<BasInventoryModel> list = baseMapper.queryAllInventory(idList, isSelfMade, search);
        return list;
    }
}
