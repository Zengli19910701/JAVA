package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH421;
import com.example.demo.cargoDataAnalysis.model.RdNH421Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH421Service  extends IBaseService<RdNH421> {
    //  历史数据表
    IPage<RdNH421Model> getRDList(Page<RdNH421Model> page, String stime, String etime);
}
