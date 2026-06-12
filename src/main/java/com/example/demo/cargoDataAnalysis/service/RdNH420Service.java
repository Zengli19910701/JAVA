package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH420;
import com.example.demo.cargoDataAnalysis.model.RdNH420Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH420Service extends IBaseService<RdNH420> {
    //  历史数据表
    IPage<RdNH420Model> getRDList(Page<RdNH420Model> page,  String stime,  String etime);
}
