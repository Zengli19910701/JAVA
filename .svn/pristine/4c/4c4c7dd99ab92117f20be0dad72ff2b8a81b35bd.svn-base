package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH432;
import com.example.demo.cargoDataAnalysis.model.RdNH432Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH432Service extends IBaseService<RdNH432> {
    //  历史数据表
    IPage<RdNH432Model> getRDList(Page<RdNH432Model> page, String stime, String etime);
}
