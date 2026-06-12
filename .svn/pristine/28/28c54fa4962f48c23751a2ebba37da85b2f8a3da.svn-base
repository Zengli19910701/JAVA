package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.QmsInspectionSheetItem;
import com.example.demo.station.entity.WipTaskReceiveMaterial;
import com.example.demo.station.entity.WipTaskStart;
import com.example.demo.station.model.*;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface OperatorReceiveMapper extends BaseMapper<TaskModel> {
    IPage<TaskModel> getUnReceiveTasks(Page page, @Param("userId") String userId);

    TaskModel getDetail(@Param("id") String id);

    IPage<MaterialModel> getMaterialList(Page page, @Param("id") String id);

    boolean startTask(WipTaskStart wipTaskStart);

    boolean updateTask(@Param("id") String id,@Param("state") String state,@Param("actual_start_time") Date actual_start_time);

    boolean updateOrder(@Param("id") String id,@Param("state") String state,@Param("actual_start_date") Date actual_start_date);

    List<ProductModel> getProductList( @Param("orderNo")String orderNo);

    IPage<WipTaskReceiveMaterial> getIntegrityCheckDataList(Page page, @Param("taskId")String taskId);

    List<QmsInspectionSheetItem> getSelfQmsInspectionSheetItems(@Param("taskId") String taskId);

    List<QmsInspectionSheetItem> getSpecialQmsInspectionSheetItems(@Param("taskId") String taskId);
}
