package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH422;
import com.example.demo.cargoDataAnalysis.model.RdNH422Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH422Service extends IBaseService<RdNH422> {
    //  历史数据表
    IPage<RdNH422Model> getRDList(Page<RdNH422Model> page, String stime, String etime);
}
