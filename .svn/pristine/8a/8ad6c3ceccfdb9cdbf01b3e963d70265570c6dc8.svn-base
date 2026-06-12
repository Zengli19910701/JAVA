package com.example.demo.afterservice.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.afterservice.entity.PlanLog;
import com.example.demo.afterservice.model.PlanLogModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface PlanLogService extends IBaseService<PlanLog> {
    //  考勤查看
    IPage<PlanLogModel> queryPlanLogList(Page<PlanLogModel> page,PlanLogModel search);
    //  导出按条件搜索的所有数据
    List<PlanLogModel> getAlltoExcel(PlanLogModel search);
}
