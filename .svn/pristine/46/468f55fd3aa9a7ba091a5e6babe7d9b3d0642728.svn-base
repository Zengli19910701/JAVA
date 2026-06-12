package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.mapper.WipTaskMapper;
import com.example.demo.production.model.ScRouteModel;
import com.example.demo.production.model.WipTaskModel;
import com.example.demo.production.service.WipTaskService;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

@Service
public class WipTaskServiceImpl extends BaseServiceImpl<WipTaskMapper, WipTask> implements WipTaskService {
    public List<WipTaskModel> queryWorkOrderProcessList(String workOrderId) {
        return baseMapper.queryWorkOrderProcessList(workOrderId);
    }

    public List<ScRouteModel> queryProductProcessList(Map<String, Object> map) {
        return baseMapper.queryProductProcessList(map);
    }


    //任务派工列表
    public IPage<WipTaskModel> queryWipTaskList(Page<WipTaskModel> page, String startDate, String endDate, String depId, String dispatchFlag, String search) {
        return baseMapper.queryWipTaskList(page, startDate, endDate, depId, dispatchFlag, search);
    }

    //班组任务列表
    public IPage<WipTaskModel> queryAllList(Page<WipTaskModel> page, String startDate, String endDate, String teamId, String state, String taskState, String search) {
        return baseMapper.queryAllList(page, startDate, endDate, teamId, state, taskState, search);
    }

    public List<ScRouteModel> queryRouteList(String erpOrderId) {
        return baseMapper.queryRouteList(erpOrderId);
    }


}