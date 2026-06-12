package com.example.demo.cargoDataAnalysis.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.RdNH424;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface RdNH424S1Service extends IBaseService<RdNH424> {

    //向slave1库写数据
    void insertDt(RdNH424 rd);
}
