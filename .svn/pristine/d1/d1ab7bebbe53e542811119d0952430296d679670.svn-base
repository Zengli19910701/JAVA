package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH423;
import com.example.demo.cargoDataAnalysis.model.RdNH423Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH423Service extends IBaseService<RdNH423> {
    //  历史数据表
    IPage<RdNH423Model> getRDList(Page<RdNH423Model> page, String stime, String etime);
}
