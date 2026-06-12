package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH418;
import com.example.demo.cargoDataAnalysis.model.RdNH418Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH418Service  extends IBaseService<RdNH418> {
    //  历史数据表
    IPage<RdNH418Model> getRDList(Page<RdNH418Model> page, String stime, String etime);
}
