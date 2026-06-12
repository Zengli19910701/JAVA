package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.model.ScRouteModel;
import com.example.demo.production.model.WipTaskModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface WipTaskService extends IBaseService<WipTask> {
    List<WipTaskModel> queryWorkOrderProcessList(String workOrderId);

    List<ScRouteModel> queryProductProcessList(Map<String, Object> map);
    //任务派工列表
    IPage<WipTaskModel> queryWipTaskList(Page<WipTaskModel> page, String startDate, String endDate, String depId, String dispatchFlag, String search);

    //班组任务列表
    IPage<WipTaskModel> queryAllList(Page<WipTaskModel> page, String startDate, String endDate, String teamId, String state, String taskState, String search);

    List<ScRouteModel> queryRouteList(String erpOrderId);

}