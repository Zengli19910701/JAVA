package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.csicit.ace.interfaces.service.ISecurity;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.entity.WipTaskReceiveMaterial;
import com.example.demo.station.entity.WipTaskStart;
import com.example.demo.station.mapper.OperatorReceiveMapper;
import com.example.demo.station.mapper.QmsInspectionSheetItemMapper;
import com.example.demo.station.mapper.QmsInspectionSheetMapper;
import com.example.demo.station.model.*;
import com.example.demo.station.service.IOperatorReceiveService;
import javafx.concurrent.Task;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class OperatorReceiveServiceImpl extends ServiceImpl<OperatorReceiveMapper, TaskModel> implements IOperatorReceiveService {
    @Autowired
    private OperatorReceiveMapper operatorReceiveMapper;
    @Autowired
    QmsInspectionSheetMapper qmsInspectionSheetMapper;
    @Autowired
    QmsInspectionSheetItemMapper qmsInspectionSheetItemMapper;
    @Autowired
    private ISecurity security;

    @Override
    public IPage<TaskModel> getUnReceiveTasks(Page<TaskModel> page, String userId){
        return operatorReceiveMapper.getUnReceiveTasks(page,userId);
    }

    @Override
    public TaskModel getDetail(String id){
        return operatorReceiveMapper.getDetail(id);
    }

    @Override
    public IPage<MaterialModel> getMaterialList(Page<MaterialModel> page, String id) {
        return operatorReceiveMapper.getMaterialList(page,id);
    }

//    @Override
//    public boolean startTask(WipTaskStart wipTaskStart){
//        return operatorReceiveMapper.startTask(wipTaskStart);
//    }

    @Override
    @Transactional
    public boolean start(TaskModel taskModel){
        try{
            UUID uuid = UUID.randomUUID();
            Date actualDate=taskModel.getActualStartTime();

            WipTaskStart wipTaskStart =new WipTaskStart();
            wipTaskStart.setID(uuid.toString());
            wipTaskStart.setTASK_ID(taskModel.getId());
            wipTaskStart.setSTART_TIME(actualDate);
            wipTaskStart.setSTART_USER_ID(taskModel.getStartPerson());
            operatorReceiveMapper.startTask(wipTaskStart);
            operatorReceiveMapper.updateTask(taskModel.getId(),"生产",actualDate);
            this.selfInspectionPreparation(taskModel.getId());
            if(taskModel.getInspectionFlag().contains("0")){
                this.specialInspectionPreparation(taskModel.getId());
            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateTask(String id,String state,Date actual_start_time){
        return operatorReceiveMapper.updateTask(id,state,actual_start_time);
    }

    @Override
    public boolean updateOrder(String id, String state, Date actual_start_date){
        return operatorReceiveMapper.updateOrder(id,state,actual_start_date);
    }

    @Override
    public List<ProductModel> getProductList(String orderNo){
        return operatorReceiveMapper.getProductList(orderNo);
    }

    @Override
    public IPage<WipTaskReceiveMaterial> getIntegrityCheckDataList(Page<WipTaskReceiveMaterial> page, String taskId) {
        return operatorReceiveMapper.getIntegrityCheckDataList(page,taskId);
    }

    @Transactional
    public boolean selfInspectionPreparation(String taskId){
        try{
            List<QmsInspectionSheetItem> qmsInspectionSheetItems=operatorReceiveMapper.getSelfQmsInspectionSheetItems(taskId);;
            String sheetId = UUID.randomUUID().toString();
            QmsInspectionSheet qmsInspectionSheet=new QmsInspectionSheet(
                    sheetId,
                    taskId,
                    security.getCurrentUser().getId(),
                    security.getCurrentUser().getRealName(),
                    new Date(),
                    1
            );

            qmsInspectionSheetMapper.insert(qmsInspectionSheet);

            for (QmsInspectionSheetItem qmsInspectionSheetItem: qmsInspectionSheetItems) {
                qmsInspectionSheetItem.setId(UUID.randomUUID().toString());
                qmsInspectionSheetItem.setSheetId(sheetId);
                qmsInspectionSheetItemMapper.insert(qmsInspectionSheetItem);
            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Transactional
    public boolean specialInspectionPreparation(String taskId){
        try{
            List<QmsInspectionSheetItem> qmsInspectionSheetItems=operatorReceiveMapper.getSpecialQmsInspectionSheetItems(taskId);;
            String sheetId = UUID.randomUUID().toString();
            QmsInspectionSheet qmsInspectionSheet=new QmsInspectionSheet(
                    sheetId,
                    taskId,
                    security.getCurrentUser().getId(),
                    security.getCurrentUser().getRealName(),
                    new Date(),
                    0
            );

            qmsInspectionSheetMapper.insert(qmsInspectionSheet);

            for (QmsInspectionSheetItem qmsInspectionSheetItem: qmsInspectionSheetItems) {
                qmsInspectionSheetItem.setId(UUID.randomUUID().toString());
                qmsInspectionSheetItem.setSheetId(sheetId);
                qmsInspectionSheetItemMapper.insert(qmsInspectionSheetItem);
            }

            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
