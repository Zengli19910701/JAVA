package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.Alarm426;
import com.example.demo.cargoDataAnalysis.model.Alarm426Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface Alarm426S1Service  extends IBaseService<Alarm426> {
    //  所有报警数据查询
    IPage<Alarm426Model> getRDList(Page<Alarm426Model> page, String stime, String etime);

    //正在报警数据查询
    IPage<Alarm426Model> getAlarmingList(Page<Alarm426Model> page, String stime, String etime);
}
