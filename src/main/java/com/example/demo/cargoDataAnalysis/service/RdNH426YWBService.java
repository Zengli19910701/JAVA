package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH426YWB;
import com.example.demo.cargoDataAnalysis.model.RdNH426YWBModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH426YWBService extends IBaseService<RdNH426YWB> {
    //  历史数据表
    IPage<RdNH426YWBModel> getRDList(Page<RdNH426YWBModel> page, String stime, String etime);
}
