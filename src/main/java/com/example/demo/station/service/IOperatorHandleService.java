package com.example.demo.station.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.entity.WipTaskEndUser;
import com.example.demo.station.entity.WipTaskEnd;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.InspectionRecordModel;
import com.example.demo.station.model.TaskModel;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface IOperatorHandleService extends IService<TaskModel> {
    IPage<TaskModel> getHandleTasks(Page<TaskModel> page,String userId);

    TaskModel getDetail(String id);

    IPage<InspectionItemModel> getInspectionItems(Page<InspectionItemModel> page, String id);

    boolean finish(JSONObject params);

    IPage<InspectionRecordModel> getInspectionRecords(Page<InspectionRecordModel> page,String taskId);
}
