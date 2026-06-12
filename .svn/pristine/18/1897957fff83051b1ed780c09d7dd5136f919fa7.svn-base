package com.example.demo.check.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.check.entity.InspectionStandardItem;
import com.example.demo.check.mapper.InspectionStandardItemMapper;
import com.example.demo.check.model.InspectionStandardItemRecords;
import com.example.demo.check.service.InspectionStandardItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class InspectionStandardItemServiceImpl extends BaseServiceImpl<InspectionStandardItemMapper, InspectionStandardItem> implements InspectionStandardItemService {

    @Autowired
    private InspectionStandardItemService inspectionStandardItemService;

    //  检验记录项列表
    public List<InspectionStandardItem> queryInspectionStandardItemList(Map<String, Object> params) {
        return baseMapper.queryInspectionStandardItemList(params);
    }


    public boolean addOrUpdateStandardItem(Map<String, Object> params) {
        String standId = params.get("standardId").toString();
        //添加
        List<InspectionStandardItemRecords> stores1 = new ArrayList<>();
        List<Map<String, Object>> list1 = (List<Map<String, Object>>) params.get("insertRecords");
        for (int i = 0; i < list1.size(); i++) {
            Map<String, Object> map = list1.get(i);
            InspectionStandardItemRecords item =
                    new InspectionStandardItemRecords((String) map.get("id"), (Integer.parseInt(map.get("sequence").toString())), (String) map.get("description"),
                            (String) map.get("category"), (String) map.get("unit"), (String) map.get("standId"));
            stores1.add(item);
        }
        List<InspectionStandardItem> insertRecords = new ArrayList<>();
        for (InspectionStandardItemRecords dou : stores1) {
            InspectionStandardItem inspectionStandardItem = new InspectionStandardItem();
            inspectionStandardItem.setId(dou.getId());
            inspectionStandardItem.setSequence(dou.getSequence());
            inspectionStandardItem.setDescription(dou.getDescription());
            inspectionStandardItem.setCategory(dou.getCategory());
            inspectionStandardItem.setUnit(dou.getUnit());
            inspectionStandardItem.setStandId(dou.getStandId());
            insertRecords.add(inspectionStandardItem);
        }
        System.out.println("insertRecords");
        System.out.println(insertRecords.size());
        System.out.println("11111111111111111111111");


        //修改
        List<InspectionStandardItemRecords> stores2 = new ArrayList<>();
        List<Map<String, Object>> list2 = (List<Map<String, Object>>) params.get("updateRecords");
        for (int i = 0; i < list2.size(); i++) {
            Map<String, Object> map = list2.get(i);
            InspectionStandardItemRecords item =
                    new InspectionStandardItemRecords((String) map.get("id"), (Integer.parseInt(map.get("sequence").toString())), (String) map.get("description"),
                            (String) map.get("category"), (String) map.get("unit"), (String) map.get("standId"));
            stores2.add(item);
        }
        List<InspectionStandardItem> updateRecords = new ArrayList<>();
        for (InspectionStandardItemRecords dou : stores2) {
            InspectionStandardItem inspectionStandardItem = new InspectionStandardItem();
            inspectionStandardItem.setId(dou.getId());
            inspectionStandardItem.setSequence(dou.getSequence());
            inspectionStandardItem.setDescription(dou.getDescription());
            inspectionStandardItem.setCategory(dou.getCategory());
            inspectionStandardItem.setUnit(dou.getUnit());
            inspectionStandardItem.setStandId(dou.getStandId());
            updateRecords.add(inspectionStandardItem);
        }
        System.out.println("updateRecords");
        System.out.println(updateRecords.size());
        System.out.println("11111111111111111111111");

        //删除
        List<InspectionStandardItemRecords> stores3 = new ArrayList<>();
        List<Map<String, Object>> list3 = (List<Map<String, Object>>) params.get("removeRecords");
        for (int i = 0; i < list3.size(); i++) {
            Map<String, Object> map = list3.get(i);
            InspectionStandardItemRecords item =
                    new InspectionStandardItemRecords((String) map.get("id"), (Integer.parseInt(map.get("sequence").toString())), (String) map.get("description"),
                            (String) map.get("category"), (String) map.get("unit"), (String) map.get("standId"));
            stores3.add(item);
        }

        String ids = "";
        for (InspectionStandardItemRecords dou : stores3) {
            ids += dou.getId() + ',';
        }

        System.out.println("removeRecord ids.length");
        System.out.println(ids.length());
        System.out.println("11111111111111111111111");

        if (insertRecords.size() > 0) {
            inspectionStandardItemService.saveBatch(insertRecords);
        }
        if (updateRecords.size() > 0) {
            inspectionStandardItemService.updateBatchById(updateRecords);
        }
        inspectionStandardItemService.removeByIds(Arrays.asList(ids.split(",")));

        List<InspectionStandardItem> items = inspectionStandardItemService.list(new QueryWrapper<InspectionStandardItem>().eq("stand_id", standId));

        Map<String, Object> resultMap = new HashMap<>();

        if (items.size() > 0) {
            return true;
        } else {
            throw new RuntimeException("操作失败 至少应该存在一条记录项");
        }
    }
}
