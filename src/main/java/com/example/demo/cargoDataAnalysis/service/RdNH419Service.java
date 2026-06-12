package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH419;
import com.example.demo.cargoDataAnalysis.model.RdNH419Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH419Service extends IBaseService<RdNH419> {
    //  历史数据表
    IPage<RdNH419Model> getRDList(Page<RdNH419Model> page, String stime, String etime);
}
