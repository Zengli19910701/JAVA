package com.example.demo.basic.service;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasInventory;
import com.example.demo.basic.model.BasInventoryModel;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BasInventoryService extends IBaseService<BasInventory> {
    List<InventoryCategoryTreeModel> queryTree();

    IPage<BasInventoryModel> queryInventoryList(Page<BasInventoryModel> page, String firstDataId, Integer isSelfMade, String search);

    List<BasInventoryModel> queryAllInventory(String firstDataId, Integer isSelfMade, String search);
}
