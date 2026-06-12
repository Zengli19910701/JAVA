package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH426YWA;
import com.example.demo.cargoDataAnalysis.model.RdNH426YWAModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH426YWAService extends IBaseService<RdNH426YWA> {
    //  历史数据表
    IPage<RdNH426YWAModel> getRDList(Page<RdNH426YWAModel> page, String stime, String etime);
}
