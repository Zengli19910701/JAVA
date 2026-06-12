package com.example.demo.station.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.TaskModel;
import netscape.javascript.JSObject;

import java.util.List;

public interface IInspectorReceiveService extends IService<TaskModel> {
    IPage<TaskModel> queryReceiveTask(Page<TaskModel> page,String userId);

    TaskModel getReceiveItemDetail(String id);

    boolean qualified(JSONObject params);

    boolean unqualified(JSONObject params);

    String getProcessId(String id);

    boolean repair(JSONObject params);

    TaskModel getRepairTask(String repairId);
}
