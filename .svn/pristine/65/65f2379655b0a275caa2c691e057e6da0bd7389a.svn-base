package com.example.demo.logistics.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.logistics.entity.Task;
import com.example.demo.logistics.model.TaskModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface TaskService extends IBaseService<Task> {
    //  转运任务详情信息列表
    IPage<TaskModel> queryTaskList(Page<TaskModel> page,  TaskModel searchModel);
    //  导出按条件搜索的所有数据
    List<TaskModel> getAlltoExcel(TaskModel searchModel);
}
