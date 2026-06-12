package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.QmsInspectionSheet;
import com.example.demo.station.entity.WipTaskEndUser;
import com.example.demo.station.model.InspectionItemModel;
import com.example.demo.station.model.TaskModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OperatorFinishMapper extends BaseMapper<TaskModel> {
    IPage<TaskModel> getFinishTasks(Page page,@Param("userId") String userId);

    TaskModel getDetail(@Param("id") String id);

    IPage<WipTaskEndUser> getEndUsers(Page page, @Param("taskId") String taskId);
}
