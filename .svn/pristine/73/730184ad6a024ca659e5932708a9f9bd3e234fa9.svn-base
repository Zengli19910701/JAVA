package com.example.demo.technology.service.impl;

import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.ComponentSample;
import com.example.demo.technology.mapper.ComponentSampleMapper;
import com.example.demo.technology.service.ComponentSampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service("componentSampleService")
public class ComponentSampleServiceImpl extends BaseServiceImpl<ComponentSampleMapper, ComponentSample> implements ComponentSampleService {
    @Autowired
    BpmManager bpmManager;

    @Override
    public boolean addComponentSample(ComponentSample componentSample){
        componentSample.setCreateTime(LocalDateTime.now());
        componentSample.setCreateUser(securityUtils.getCurrentUserId());
        if(!save(componentSample)){
            return false;
        }
        bpmManager.createFlowInstanceByCode(componentSample.getFlowCode(),componentSample.getId());
        return true;
    }
}
