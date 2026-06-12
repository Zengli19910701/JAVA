package com.example.demo.afterservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.afterservice.entity.AreaCity;
import com.example.demo.afterservice.entity.Plan;
import com.example.demo.afterservice.entity.ServiceType;
import com.example.demo.afterservice.model.PlanModel;
import com.example.demo.logistics.entity.Task;
import com.example.demo.logistics.model.TaskModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PlanMapper extends BaseMapper<Plan> {
    //  计划详情信息列表
    IPage<PlanModel> queryTaskList(Page<PlanModel> page, @Param("search") PlanModel search);

    List<AreaCity> getprovincelist();

    List<AreaCity> getcity(@Param("areapro")String areapro);

    AreaCity getAreabypc(@Param("areapro")String areapro, @Param("areac")String areac);

    List<ServiceType> getAllServiceType();

    String getplannum(@Param("servicetypeId")String servicetypeId);
    String getplannum1();

    List<PlanModel> getshadmin();

    long getUserIdByStaffNo(@Param("StaffNo")String StaffNo);

    String getUserNameByStaffNo(@Param("StaffNo")Long StaffNo);
    String getAreaNameByid(@Param("cityId")Long cityId);

}
