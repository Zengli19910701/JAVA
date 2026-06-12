package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH431;
import com.example.demo.cargoDataAnalysis.model.RdNH431Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH431Service  extends IBaseService<RdNH431> {
    //  历史数据表
    IPage<RdNH431Model> getRDList(Page<RdNH431Model> page, String stime, String etime);
}
