package com.example.demo.station.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.interfaces.service.ISecurity;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.mapper.WipTaskMapper;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.entity.WipTaskReceiveMaterial;
import com.example.demo.station.mapper.InspectorReceiveMapper;
import com.example.demo.station.mapper.QmsInspectionSheetItemMapper;
import com.example.demo.station.mapper.QmsInspectionSheetMapper;
import com.example.demo.station.mapper.WipTaskReceiveMaterialMapper;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.TaskModel;
import com.example.demo.station.service.IInspectorReceiveService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class InspectorReceiveServiceImpl extends ServiceImpl<InspectorReceiveMapper, TaskModel> implements IInspectorReceiveService {
    @Autowired
    private InspectorReceiveMapper inspectorReceiveMapper;
    @Autowired
    QmsInspectionSheetMapper qmsInspectionSheetMapper;
    @Autowired
    QmsInspectionSheetItemMapper qmsInspectionSheetItemMapper;
    @Autowired
    private ISecurity security;
    @Autowired
    BpmManager bpmManager;
    @Autowired
    private WipTaskMapper wipTaskMapper;
    @Autowired
    private WipTaskReceiveMaterialMapper wipTaskReceiveMaterialMapper;

    @Override
    public IPage<TaskModel> queryReceiveTask(Page<TaskModel> page,String userId){
        return inspectorReceiveMapper.queryReceiveTask(page,userId);
    }

    @Override
    public TaskModel getReceiveItemDetail(String id){
        return inspectorReceiveMapper.getReceiveItemDetail(id);
    }

    @Override
    @Transactional
    public boolean qualified(JSONObject params) {
        QmsInspectionSheet qmsInspectionSheet= JSON.parseObject(params.getString("qmsInspectionSheet"),QmsInspectionSheet.class);
        WipTask wipTask=JSON.parseObject(params.getString("wipTask"),WipTask.class);
        try {
            qmsInspectionSheetMapper.updateById(qmsInspectionSheet);
            wipTaskMapper.updateById(wipTask);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    @Transactional
    public boolean unqualified(JSONObject params) {
        QmsInspectionSheet qmsInspectionSheet= JSON.parseObject(params.getString("qmsInspectionSheet"),QmsInspectionSheet.class);
        WipTask wipTask=JSON.parseObject(params.getString("wipTask"),WipTask.class);
        try {
            qmsInspectionSheetMapper.updateById(qmsInspectionSheet);
            if(wipTask.getId()!=null){
                wipTaskMapper.updateById(wipTask);
            }
            if(qmsInspectionSheet.getFlowCode()!=null){
                bpmManager.createFlowInstanceByCode(qmsInspectionSheet.getFlowCode(),qmsInspectionSheet.getId());
            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public String getProcessId(String id) {
        return inspectorReceiveMapper.getProcessId(id);
    }

    @Override
    @Transactional
    public boolean repair(JSONObject params){
        TaskModel taskModel= JSON.parseObject(params.getString("taskModel"),TaskModel.class);
        QmsInspectionSheet qmsInspectionSheet=JSON.parseObject(params.getString("qmsInspectionSheet"),QmsInspectionSheet.class);
        String repairId=UUID.randomUUID().toString();
        WipTask wipTask=wipTaskMapper.selectById(taskModel.getId());
        wipTask.setId(repairId);
        wipTask.setState(taskModel.getState());
        wipTask.setPlanStartTime(taskModel.getPlanStartTime());
        wipTask.setPlanEndTime(taskModel.getPlanEndTime());
        wipTask.setTaskType(taskModel.getTaskType());
        wipTask.setActualStartTime(null);
        wipTask.setActualEndTime(null);
        wipTask.setInspectionResult(null);
        wipTask.setDispatchFlag(0);

        qmsInspectionSheet.setRepairId(repairId);

        List<WipTaskReceiveMaterial> wipTaskReceiveMaterialList=wipTaskReceiveMaterialMapper
                .selectList(new QueryWrapper<WipTaskReceiveMaterial>()
                        .eq("task_id",taskModel.getId()));
        for (WipTaskReceiveMaterial material:wipTaskReceiveMaterialList) {
            material.setId(UUID.randomUUID().toString());
            material.setTaskId(repairId);
            material.setIsReceive(0);
            material.setScanCode(null);
        }

        try {
            wipTaskMapper.insert(wipTask);
            qmsInspectionSheetMapper.updateById(qmsInspectionSheet);
            for (WipTaskReceiveMaterial material : wipTaskReceiveMaterialList) {
                wipTaskReceiveMaterialMapper.insert(material);
            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public TaskModel getRepairTask(String repairId){
        return inspectorReceiveMapper.getRepairTask(repairId);
    }
}
