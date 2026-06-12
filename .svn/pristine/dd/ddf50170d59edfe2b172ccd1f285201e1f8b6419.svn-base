package com.example.demo.check.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.check.entity.CheckItem;
import com.example.demo.check.mapper.CheckItemMapper;
import com.example.demo.check.model.CheckItemModel;
import com.example.demo.check.service.CheckItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckItemServiceImpl extends BaseServiceImpl<CheckItemMapper, CheckItem> implements CheckItemService {

    @Autowired
    BasInventoryCategoryService basInventoryCategoryService;

    public IPage<CheckItemModel> queryCheckItemList(IPage<?> page, List<String> idList, String search) {
        return baseMapper.queryCheckItemList(page,idList,search);
    }

    public CheckItemModel getCheckItemInfo(String id) {
        return baseMapper.getCheckItemInfo(id);
    }

}
