package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.station.model.TaskModel;

public interface IInspectorFinishService extends IService<TaskModel> {
    IPage<TaskModel> getFinishTasks(Page<TaskModel> page,String userId);

    TaskModel getDetail(String id);
}
