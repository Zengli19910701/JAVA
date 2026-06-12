package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.mapper.BasInventoryCategoryMapper;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BasInventoryCategoryServiceImpl extends BaseServiceImpl<BasInventoryCategoryMapper,BasInventoryCategory> implements BasInventoryCategoryService {

    public List<InventoryCategoryTreeModel> queryTree() {
        List<BasInventoryCategory> ist = baseMapper.queryCategoryList();
        List<InventoryCategoryTreeModel> list = FindsInventoryCategoryChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }


    public List<String> queryChildIdList(String id) {
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        List<BasInventoryCategory> ist = this.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, id);
        return idList;
    }


}
