package com.example.demo.LPG3300.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300devAlarmInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.LPG3300.model.Lpg3300devAlarmInfoModel;
import javax.transaction.Transactional;

/**
* @author admin
* @description 针对表【LPG3300DEV_ALARM_INFO】的数据库操作Service
* @createDate 2024-07-25 09:59:36
*/

@Transactional
public interface Lpg3300devAlarmInfoService extends IService<Lpg3300devAlarmInfo> {
    IPage<Lpg3300devAlarmInfoModel> getSAList(Page<Lpg3300devAlarmInfoModel> page,
                                              String stime,
                                              String etime,
                                              String devname);

    IPage<Lpg3300devAlarmInfoModel> getMAList(Page<Lpg3300devAlarmInfoModel> page,
                                              String stime,
                                              String etime);

}
