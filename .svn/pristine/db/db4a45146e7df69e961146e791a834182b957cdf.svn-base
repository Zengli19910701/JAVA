package com.example.demo.logistics.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.logistics.entity.Task;
import com.example.demo.logistics.mapper.TaskMapper;
import com.example.demo.logistics.model.TaskModel;
import com.example.demo.logistics.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class TaskServiceImpl extends BaseServiceImpl<TaskMapper, Task> implements TaskService {
    //  转运任务详情信息列表
    public IPage<TaskModel> queryTaskList(Page<TaskModel> page,  TaskModel searchModel){
        return baseMapper.queryTaskList(page, searchModel);
    }
    //  导出按条件搜索的所有数据
    public List<TaskModel> getAlltoExcel(TaskModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }
}
