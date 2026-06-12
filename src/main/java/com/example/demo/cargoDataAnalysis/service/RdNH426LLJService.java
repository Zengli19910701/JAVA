package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH426LLJ;
import com.example.demo.cargoDataAnalysis.model.RdNH426LLJModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH426LLJService  extends IBaseService<RdNH426LLJ> {
    //  历史数据表
    IPage<RdNH426LLJModel> getRDList(Page<RdNH426LLJModel> page, String stime, String etime);
}
