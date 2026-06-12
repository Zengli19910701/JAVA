package com.example.demo.afterservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.afterservice.entity.Plan;
import com.example.demo.afterservice.model.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StaManageMapper extends BaseMapper<Plan> {
    //计划完成周期表
    IPage<PlanfinishModel> queryPlanfinish(Page<PlanfinishModel> page, @Param("searchModel") PlanfinishModel search);
    //  导出按条件搜索的所有数据
    List<PlanfinishModel> getPlanfinishExcel(@Param("searchModel") PlanfinishModel search);

	//计划类型状态统计表
    List<PlantypeModel> queryPlantype(@Param("searchModel") PlantypeModel search);

    //管理员计划统计表
    IPage<PlanadminModel> queryPlanadmin(Page<PlanadminModel> page, @Param("searchModel") PlanadminModel search);
    //  导出按条件搜索的所有数据
    List<PlanadminModel> getPlanadminExcel(@Param("searchModel") PlanadminModel search);

    //计划主表
    List<PlanModel> queryPlan(@Param("searchModel") PlanModel search);
    List<PlanLogModel> queryPlanLog(@Param("searchModel")PlanLogModel search);
    List<AttendanceModel> queryAttendance(@Param("searchModel")AttendanceModel search);


    //区域人员情况表
    List<PersonOfAreaStaticModel> queryPersonOfAreaStatic(@Param("searchModel") PersonOfAreaStaticModel search);

    //部门人员出差统计表
    IPage<DeptAttendanceModel> queryDeptAttendance(Page<DeptAttendanceModel> page, @Param("searchModel") DeptAttendanceModel search);
    //  导出按条件搜索的所有数据
    List<DeptAttendanceModel> getDeptAttendanceExcel(@Param("searchModel") DeptAttendanceModel search);

    //人员服务统计表
    IPage<UserAttendanceModel> queryUserAttendance(Page<UserAttendanceModel> page, @Param("searchModel") UserAttendanceModel search);
    //  导出按条件搜索的所有数据
    List<UserAttendanceModel> getUserAttendanceExcel(@Param("searchModel") UserAttendanceModel search);
}

