package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.WipTaskEndUser;
import com.example.demo.station.mapper.OperatorFinishMapper;
import com.example.demo.station.mapper.WipTaskEndUserMapper;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.TaskModel;
import com.example.demo.station.service.IOperatorFinishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import java.util.List;

@Service
@Slf4j
public class OperatorFinishServiceImpl extends ServiceImpl<OperatorFinishMapper,TaskModel> implements IOperatorFinishService {
    @Autowired
    private OperatorFinishMapper operatorFinishMapper;
    @Autowired
    private WipTaskEndUserMapper wipTaskEndUserMapper;

    @Override
    public IPage<TaskModel> getFinishTasks(Page<TaskModel> page,String userId){
        return operatorFinishMapper.getFinishTasks(page,userId);
    }

    @Override
    public TaskModel getDetail(String id){
        return operatorFinishMapper.getDetail(id);
    }

    @Override
    public IPage<WipTaskEndUser> getEndUsers(Page<WipTaskEndUser> page, String taskId) {
        return operatorFinishMapper.getEndUsers(page,taskId);
    }
}
