package com.example.demo.LPG3300.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300djzt02;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import com.example.demo.LPG3300.model.Lpg3300djzt02Model;
import org.springframework.transaction.annotation.Transactional;

/**
* @author admin
* @description 针对表【LPG3300DJZT02】的数据库操作Service
* @createDate 2024-07-19 16:00:53
*/
@Transactional
public interface Lpg3300djzt02Service extends IService<Lpg3300djzt02> {
    IPage<Lpg3300djzt02Model> getHistoryList(Page<Lpg3300djzt02Model> page,
                                             String stime,
                                             String etime);

}
