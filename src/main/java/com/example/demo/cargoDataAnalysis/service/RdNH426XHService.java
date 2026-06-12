package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH426XH;
import com.example.demo.cargoDataAnalysis.model.RdNH426XHModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH426XHService  extends IBaseService<RdNH426XH> {
    //  历史数据表
    IPage<RdNH426XHModel> getRDList(Page<RdNH426XHModel> page, String stime, String etime);
}
