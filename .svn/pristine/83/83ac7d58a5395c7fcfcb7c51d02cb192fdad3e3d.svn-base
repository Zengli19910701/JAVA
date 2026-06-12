package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.entity.WipTaskEndUser;
import com.example.demo.station.entity.WipTaskEnd;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.InspectionRecordModel;
import com.example.demo.station.model.TaskModel;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface OperatorHandleMapper extends BaseMapper<TaskModel> {
    IPage<TaskModel> getHandleTasks(Page page,@Param("userId") String userId);

    TaskModel getDetail(@Param("id") String id);

    IPage<InspectionItemModel> getInspectionItems(Page page, @Param("id") String id);

    boolean finishTask(WipTaskEnd wipTaskEnd);

    boolean addOperator(List<WipTaskEndUser> wipTaskEndUserList);

    IPage<InspectionRecordModel> getInspectionRecords(Page page,@Param("taskId")String taskId);
}
