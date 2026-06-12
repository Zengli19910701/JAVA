package com.example.demo.afterservice.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.afterservice.entity.PlanLog;
import com.example.demo.afterservice.mapper.PlanLogMapper;
import com.example.demo.afterservice.model.PlanLogModel;
import com.example.demo.afterservice.service.PlanLogService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class PlanLogServiceImpl extends BaseServiceImpl<PlanLogMapper, PlanLog> implements PlanLogService {
    //  考勤查看
    public IPage<PlanLogModel> queryPlanLogList(Page<PlanLogModel> page, PlanLogModel search){
        return baseMapper.queryPlanLogList(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<PlanLogModel> getAlltoExcel(PlanLogModel search){
        return baseMapper.getAlltoExcel(search);
    }
}
