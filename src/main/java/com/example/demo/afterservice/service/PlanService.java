package com.example.demo.afterservice.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.afterservice.entity.AreaCity;
import com.example.demo.afterservice.entity.Plan;
import com.example.demo.afterservice.entity.ServiceType;
import com.example.demo.afterservice.model.PlanModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface PlanService extends IBaseService<Plan> {
    //  转运任务详情信息列表
    IPage<PlanModel> queryTaskList(Page<PlanModel> page, PlanModel search);

    List<AreaCity> getprovincelist();

    List<AreaCity> getcity(String areapro);

    AreaCity getAreabypc(String areapro, String areac);

    List<ServiceType> getAllServiceType();

    String getplannum(String servicetypeId);

    List<PlanModel> getshadmin();

    long getUserIdByStaffNo(String StaffNo);

    String getUserNameByStaffNo(Long StaffNo);

    String getAreaNameByid(Long cityId);

}
