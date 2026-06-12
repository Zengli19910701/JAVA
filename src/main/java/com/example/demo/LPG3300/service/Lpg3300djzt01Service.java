package com.example.demo.LPG3300.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300djzt01;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.LPG3300.model.Lpg3300devAlarmInfoModel;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface Lpg3300djzt01Service extends IService<Lpg3300djzt01> {
    IPage<Lpg3300djzt01Model> getHistoryList(Page<Lpg3300djzt01Model> page,
                                             String stime,
                                             String etime);

}
