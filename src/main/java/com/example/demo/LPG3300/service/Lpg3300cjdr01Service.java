package com.example.demo.LPG3300.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300cjdr01;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.LPG3300.model.Lpg3300cjdr01Model;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import org.springframework.transaction.annotation.Transactional;

/**
* @author admin
* @description 针对表【LPG3300CJDR01】的数据库操作Service
* @createDate 2024-07-19 16:01:14
*/
@Transactional
public interface Lpg3300cjdr01Service extends IService<Lpg3300cjdr01> {
    IPage<Lpg3300cjdr01Model> getHistoryList(Page<Lpg3300cjdr01Model> page,
                                             String stime,
                                             String etime);

}
