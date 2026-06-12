package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.station.mapper.InspectorFinishMapper;
import com.example.demo.station.model.TaskModel;
import com.example.demo.station.service.IInspectorFinishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InspectorFinishServiceImpl extends ServiceImpl<InspectorFinishMapper, TaskModel> implements IInspectorFinishService {
    @Autowired
    private InspectorFinishMapper inspectorFinishMapper;

    @Override
    public IPage<TaskModel> getFinishTasks(Page<TaskModel> page,String userId){
        return inspectorFinishMapper.getFinishTasks(page,userId);
    }

    @Override
    public TaskModel getDetail(String id){
        return inspectorFinishMapper.getDetail(id);
    }
}
