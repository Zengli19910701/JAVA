package com.example.demo.afterservice.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.afterservice.entity.Plan;
import com.example.demo.afterservice.model.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface StaManageService extends IBaseService<Plan> {
    //计划完成周期表
    IPage<PlanfinishModel> queryPlanfinish(Page<PlanfinishModel> page,PlanfinishModel search);
    //  导出按条件搜索的所有数据
    List<PlanfinishModel> getPlanfinishExcel(PlanfinishModel search);

    //计划类型状态统计表
    List<PlantypeModel> queryPlantype(PlantypeModel search);

    //管理员计划统计表
    IPage<PlanadminModel> queryPlanadmin(Page<PlanadminModel> page,PlanadminModel search);
    //  导出按条件搜索的所有数据
    List<PlanadminModel> getPlanadminExcel(PlanadminModel search);

    //计划主表
    List<PlanModel> queryPlan(PlanModel search);
    List<PlanLogModel> queryPlanLog(PlanLogModel search);
    List<AttendanceModel> queryAttendance(AttendanceModel search);

    //区域人员情况表
    List<PersonOfAreaStaticModel> queryPersonOfAreaStatic(PersonOfAreaStaticModel search);

    //部门人员出差统计表
    IPage<DeptAttendanceModel> queryDeptAttendance(Page<DeptAttendanceModel> page, DeptAttendanceModel search);
    //  导出按条件搜索的所有数据
    List<DeptAttendanceModel> getDeptAttendanceExcel(DeptAttendanceModel search);

    //人员服务统计表
    IPage<UserAttendanceModel> queryUserAttendance(Page<UserAttendanceModel> page,UserAttendanceModel search);
    //  导出按条件搜索的所有数据
    List<UserAttendanceModel> getUserAttendanceExcel(UserAttendanceModel search);
}
