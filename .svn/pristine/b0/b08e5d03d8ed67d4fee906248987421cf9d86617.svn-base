package com.example.demo.check.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.check.entity.CheckItem;
import com.example.demo.check.model.CheckItemModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface CheckItemService extends IBaseService<CheckItem> {
    //Check_Item 的列表
    IPage<CheckItemModel> queryCheckItemList(IPage<?> page,List<String> idList, String search);

    CheckItemModel getCheckItemInfo(String id);

}