package com.example.demo.check.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.check.entity.InspectionStandardItem;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface InspectionStandardItemService extends IBaseService<InspectionStandardItem> {
    //  检验记录项列表
    List<InspectionStandardItem> queryInspectionStandardItemList(Map<String, Object> map);

    //添加、修改、删除检验记录项
    boolean addOrUpdateStandardItem(Map<String, Object> map);
}