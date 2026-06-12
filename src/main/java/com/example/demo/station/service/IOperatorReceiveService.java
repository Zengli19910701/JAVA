package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.station.entity.WipTaskReceiveMaterial;
import com.example.demo.station.entity.WipTaskStart;
import com.example.demo.station.model.*;

import java.util.Date;
import java.util.List;

public interface IOperatorReceiveService extends IService<TaskModel> {
    IPage<TaskModel> getUnReceiveTasks(Page<TaskModel> page, String userId);

    TaskModel getDetail(String id);

    IPage<MaterialModel> getMaterialList(Page<MaterialModel> page, String id);

//    boolean startTask(WipTaskStart wipTaskStart);

    boolean start(TaskModel taskModel);

    boolean updateTask(String id,String state,Date actual_start_time);

    boolean updateOrder(String id, String state, Date actual_start_date);

    List<ProductModel> getProductList(String orderNo);

    IPage<WipTaskReceiveMaterial> getIntegrityCheckDataList(Page<WipTaskReceiveMaterial> page, String taskId);
}
