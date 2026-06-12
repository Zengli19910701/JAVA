package com.example.demo.basic.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BasInventoryCategoryService extends IBaseService<BasInventoryCategory> {
    List<InventoryCategoryTreeModel> queryTree();

    List<String> queryChildIdList(String id);
}
