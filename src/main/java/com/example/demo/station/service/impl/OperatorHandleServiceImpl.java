package com.example.demo.station.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csicit.ace.common.utils.UuidUtils;
import com.csicit.ace.interfaces.service.ISecurity;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.mapper.WipTaskMapper;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.entity.WipTaskEndUser;
import com.example.demo.station.entity.WipTaskEnd;
import com.example.demo.station.mapper.OperatorHandleMapper;
import com.example.demo.station.mapper.QmsInspectionSheetItemMapper;
import com.example.demo.station.mapper.QmsInspectionSheetMapper;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.InspectionRecordModel;
import com.example.demo.station.model.TaskModel;
import com.example.demo.station.service.IOperatorHandleService;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;

@Service
@Slf4j
public class OperatorHandleServiceImpl extends ServiceImpl<OperatorHandleMapper, TaskModel> implements IOperatorHandleService {
    @Autowired
    private OperatorHandleMapper operatorHandleMapper;
    @Autowired
    private WipTaskMapper wipTaskMapper;

    @Override
    public IPage<TaskModel> getHandleTasks(Page<TaskModel> page,String userId){
        return operatorHandleMapper.getHandleTasks(page,userId);
    }

    @Override
    public TaskModel getDetail(String id){
        return operatorHandleMapper.getDetail(id);
    }

    @Override
    public IPage<InspectionItemModel> getInspectionItems(Page<InspectionItemModel> page, String id){
        return operatorHandleMapper.getInspectionItems(page,id);
    }

    @Override
    @Transactional
    public boolean finish(@RequestBody JSONObject params) {
        TaskModel task= JSON.parseObject(params.getString("task"),TaskModel.class);
        List<String> operatorIds=JSON.parseArray(params.getString("operatorIds"), String.class);

        WipTask wipTask=new WipTask();
        wipTask.setId(task.getId());

        UUID uuid = UUID.randomUUID();

        Date actualDate=task.getActualEndTime();

        WipTaskEnd wipTaskEnd =new WipTaskEnd();
        wipTaskEnd.setId(uuid.toString());
        wipTaskEnd.setTaskId(task.getId());
        wipTaskEnd.setEndTime(actualDate);
        wipTaskEnd.setEndUser(task.getEndUser());

        List<WipTaskEndUser> wipTaskEndUserList =new ArrayList<>();
        for (int i = 0; i < operatorIds.size(); i++) {
            wipTaskEndUserList.add(new WipTaskEndUser(
                    UuidUtils.createUUID(),
                    task.getId(),
                    uuid.toString(),
                    operatorIds.get(i)
            ));
        }

        try{
            this.operatorHandleMapper.finishTask(wipTaskEnd);
            if(!wipTaskEndUserList.isEmpty()){
                this.operatorHandleMapper.addOperator(wipTaskEndUserList);
            }
            if(task.getInspectionFlag().contains("0")){
                wipTask.setActualEndTime(actualDate);
                wipTask.setState("待检");
                wipTaskMapper.updateById(wipTask);
            }else {
                wipTask.setActualEndTime(actualDate);
                wipTask.setInspectionResult("合格");
                wipTask.setState("完成");
                wipTaskMapper.updateById(wipTask);
            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public IPage<InspectionRecordModel> getInspectionRecords(Page<InspectionRecordModel> page,String taskId) {
        return operatorHandleMapper.getInspectionRecords(page,taskId);
    }
}
