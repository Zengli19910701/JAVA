package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.cargoDataAnalysis.entity.AlarmShips;
import com.example.demo.cargoDataAnalysis.model.AlarmShipsModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface AlarmShipsS1Service extends IBaseService<AlarmShips> {
    // 根据船名和起止时间查询所有报警数据
    IPage<AlarmShipsModel> getAlarmList(Page<AlarmShipsModel> page, String shipname, String stime, String etime);
}
