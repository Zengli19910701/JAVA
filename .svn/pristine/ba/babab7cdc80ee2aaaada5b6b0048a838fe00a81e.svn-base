package com.example.demo.logistics.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.logistics.entity.Task;
import com.example.demo.logistics.model.TaskModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TaskMapper extends BaseMapper<Task> {
    //  转运任务详情信息列表
    IPage<TaskModel> queryTaskList(Page<TaskModel> page, @Param("searchModel") TaskModel searchModel);
    //  导出按条件搜索的所有数据
    List<TaskModel> getAlltoExcel(@Param("searchModel") TaskModel searchModel);
}
