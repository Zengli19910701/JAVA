package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH426ZJ;
import com.example.demo.cargoDataAnalysis.model.RdNH426ZJModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH426ZJService extends IBaseService<RdNH426ZJ> {
    //  历史数据表
    IPage<RdNH426ZJModel> getRDList(Page<RdNH426ZJModel> page, String stime, String etime);
}
