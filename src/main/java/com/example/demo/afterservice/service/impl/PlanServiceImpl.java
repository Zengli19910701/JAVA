package com.example.demo.afterservice.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.afterservice.entity.AreaCity;
import com.example.demo.afterservice.entity.Plan;
import com.example.demo.afterservice.entity.ServiceType;
import com.example.demo.afterservice.mapper.PlanMapper;
import com.example.demo.afterservice.model.PlanModel;
import com.example.demo.afterservice.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class PlanServiceImpl extends BaseServiceImpl<PlanMapper, Plan> implements PlanService {
    //  转运任务详情信息列表
    public IPage<PlanModel> queryTaskList(Page<PlanModel> page, PlanModel search){
        return baseMapper.queryTaskList(page, search);
    }

    public List<AreaCity> getprovincelist(){
        return baseMapper.getprovincelist();
    }

    public List<AreaCity> getcity(String areapro){
        return baseMapper.getcity(areapro);
    }

    public AreaCity getAreabypc(String areapro, String areac){
        return baseMapper.getAreabypc(areapro, areac);
    }

    public List<ServiceType> getAllServiceType(){
        return baseMapper.getAllServiceType();
    }

    public String getplannum(String servicetypeId){
        if (baseMapper.getplannum(servicetypeId)!=null)
        {
            return baseMapper.getplannum(servicetypeId);
        }else {
            return baseMapper.getplannum1();
        }
    }

    public List<PlanModel> getshadmin(){
        return baseMapper.getshadmin();
    }

    public long getUserIdByStaffNo(String StaffNo){
        return baseMapper.getUserIdByStaffNo(StaffNo);
    }

    public String getUserNameByStaffNo(Long StaffNo){
        return baseMapper.getUserNameByStaffNo(StaffNo);
    }
    public String getAreaNameByid(Long cityId){
        return baseMapper.getAreaNameByid(cityId);
    }

}
