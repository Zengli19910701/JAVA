package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.TaskModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface InspectorReceiveMapper extends BaseMapper<TaskModel> {
    IPage<TaskModel> queryReceiveTask(Page page,@Param("userId") String userId);

    TaskModel getReceiveItemDetail(@Param("id") String id);

    String getProcessId(@Param("id") String id);

    TaskModel getRepairTask(@Param("repairId")String repairId);
}
