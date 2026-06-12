package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.WipTaskEndUser;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.TaskModel;

import java.util.List;

public interface IOperatorFinishService extends IService<TaskModel> {
    IPage<TaskModel> getFinishTasks(Page<TaskModel> page,String userId);

    TaskModel getDetail(String id);

    IPage<WipTaskEndUser> getEndUsers(Page<WipTaskEndUser> page,String taskId);
}
