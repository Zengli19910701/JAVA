package com.example.demo.afterservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.afterservice.entity.PlanLog;
import com.example.demo.afterservice.model.PlanLogModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PlanLogMapper extends BaseMapper<PlanLog> {
    //  考勤查看
    IPage<PlanLogModel> queryPlanLogList(Page<PlanLogModel> page, @Param("searchModel") PlanLogModel search);
    //  导出按条件搜索的所有数据
    List<PlanLogModel> getAlltoExcel(@Param("searchModel") PlanLogModel search);
}
