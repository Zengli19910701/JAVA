package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.model.TaskModel;
import org.apache.ibatis.annotations.Param;

public interface InspectorFinishMapper extends BaseMapper<TaskModel> {
    IPage<TaskModel> getFinishTasks(Page page,@Param("userId") String userId);

    TaskModel getDetail(@Param("id") String id);
}
