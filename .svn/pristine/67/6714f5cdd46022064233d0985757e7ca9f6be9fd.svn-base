package com.example.demo.afterservice.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.afterservice.entity.Plan;
import com.example.demo.afterservice.mapper.StaManageMapper;
import com.example.demo.afterservice.model.*;
import com.example.demo.afterservice.service.StaManageService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class StaManageServiceImpl extends BaseServiceImpl<StaManageMapper, Plan> implements StaManageService {
    //计划完成周期表
    public IPage<PlanfinishModel> queryPlanfinish(Page<PlanfinishModel> page, PlanfinishModel search){
        return baseMapper.queryPlanfinish(page,search);
    }
    //  导出按条件搜索的所有数据
    public List<PlanfinishModel> getPlanfinishExcel(PlanfinishModel search){
        return baseMapper.getPlanfinishExcel(search);
    }

	//计划类型状态统计表
    public List<PlantypeModel> queryPlantype(PlantypeModel search){
        return  baseMapper.queryPlantype(search);
    }

    //管理员计划统计表
    public IPage<PlanadminModel> queryPlanadmin(Page<PlanadminModel> page, PlanadminModel search){
        return baseMapper.queryPlanadmin(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<PlanadminModel> getPlanadminExcel(PlanadminModel search){
        return baseMapper.getPlanadminExcel(search);
    }

    //计划主表
    public List<PlanModel> queryPlan(PlanModel search){
        return baseMapper.queryPlan(search);
    }
    public List<PlanLogModel> queryPlanLog(PlanLogModel search){
        return baseMapper.queryPlanLog(search);
    }
    public List<AttendanceModel> queryAttendance(AttendanceModel search){
        return baseMapper.queryAttendance(search);
    }

    //区域人员情况表
    public List<PersonOfAreaStaticModel> queryPersonOfAreaStatic(PersonOfAreaStaticModel search){
        return baseMapper.queryPersonOfAreaStatic(search);
    }

    //部门人员出差统计表
    public IPage<DeptAttendanceModel> queryDeptAttendance(Page<DeptAttendanceModel> page, DeptAttendanceModel search){
        return baseMapper.queryDeptAttendance(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<DeptAttendanceModel> getDeptAttendanceExcel(DeptAttendanceModel search){
        return baseMapper.getDeptAttendanceExcel(search);
    }

    //人员服务统计表
    public IPage<UserAttendanceModel> queryUserAttendance(Page<UserAttendanceModel> page, UserAttendanceModel search){
        return baseMapper.queryUserAttendance(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<UserAttendanceModel> getUserAttendanceExcel(UserAttendanceModel search){
        return baseMapper.getUserAttendanceExcel(search);
    }
}
