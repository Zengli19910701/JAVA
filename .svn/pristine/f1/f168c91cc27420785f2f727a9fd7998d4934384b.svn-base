package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH426SJB;
import com.example.demo.cargoDataAnalysis.model.RdNH426SJBModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH426SJBService  extends IBaseService<RdNH426SJB> {
    //  历史数据表
    IPage<RdNH426SJBModel> getRDList(Page<RdNH426SJBModel> page, String stime, String etime);
}
