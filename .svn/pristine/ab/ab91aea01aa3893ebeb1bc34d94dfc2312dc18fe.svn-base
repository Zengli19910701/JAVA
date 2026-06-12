package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.model.ScRouteModel;
import com.example.demo.production.model.WipTaskModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WipTaskMapper extends BaseMapper<WipTask> {
    List<WipTaskModel> queryWorkOrderProcessList(String workOrderId);

    List<ScRouteModel> queryProductProcessList(Map<String, Object> map);


    //查找派工列表（未完成订单）
    IPage<WipTaskModel> queryWipTaskList(Page<WipTaskModel> page, @Param("startDate") String startDate, @Param("endDate") String endDate, @Param("depId") String depId, @Param("dispatchFlag") String dispatchFlag, @Param("search") String search);

    //班组任务列表
    IPage<WipTaskModel> queryAllList(Page<WipTaskModel> page, @Param("startDate") String startDate, @Param("endDate") String endDate, @Param("teamId") String teamId,@Param("state") String state,@Param("taskState") String taskState, @Param("search") String search);

    //查询任务清单
    List<ScRouteModel> queryRouteList(@Param("erpOrderId") String erpOrderId);
}
