package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH426FM;
import com.example.demo.cargoDataAnalysis.model.RdNH426FMModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH426FMService  extends IBaseService<RdNH426FM> {
    //  历史数据表
    IPage<RdNH426FMModel> getRDList(Page<RdNH426FMModel> page, String stime, String etime);
}
