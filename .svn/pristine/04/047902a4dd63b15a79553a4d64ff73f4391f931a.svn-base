package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csicit.ace.bpm.BpmManager;
import com.example.demo.station.entity.WipProblem;
import com.example.demo.station.mapper.ProblemMapper;
import com.example.demo.station.model.MesUserInfoModel;
import com.example.demo.station.service.IProblemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProblemServiceImpl extends ServiceImpl<ProblemMapper, WipProblem> implements IProblemService {
    @Autowired
    private ProblemMapper problemMapper;

    @Autowired
    BpmManager bpmManager;

    @Override
    public MesUserInfoModel getMesUserInfo(String staffId) {
        return problemMapper.getMesUserInfo(staffId);
    }

    @Override
    public boolean addProblem(WipProblem wipProblem){
        if(!save(wipProblem)){
            return false;
        }
        // 创建流程实例
        bpmManager.createFlowInstanceByCode(wipProblem.getFlowCode(),wipProblem.getId());
        return true;
    }
}
