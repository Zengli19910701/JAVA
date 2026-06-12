package com.example.demo.LPG3300.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.LPG3300.entity.Lpg3300devAlarmInfo;
import com.example.demo.LPG3300.model.Lpg3300devAlarmInfoModel;
import com.example.demo.LPG3300.service.Lpg3300devAlarmInfoService;
import com.example.demo.LPG3300.mapper.Lpg3300devAlarmInfoMapper;
import org.springframework.stereotype.Service;

/**
* @author admin
* @description 针对表【LPG3300DEV_ALARM_INFO】的数据库操作Service实现
* @createDate 2024-07-25 09:59:36
*/
@Service
public class Lpg3300devAlarmInfoServiceImpl extends ServiceImpl<Lpg3300devAlarmInfoMapper, Lpg3300devAlarmInfo>
    implements Lpg3300devAlarmInfoService{
    @Override
    public IPage<Lpg3300devAlarmInfoModel> getSAList(Page<Lpg3300devAlarmInfoModel> page, String stime, String etime, String devname){
        return baseMapper.getSAList(page,stime,etime,devname);
    }

    @Override
    public IPage<Lpg3300devAlarmInfoModel> getMAList(Page<Lpg3300devAlarmInfoModel> page, String stime, String etime){
        return baseMapper.getMAList(page,stime,etime);
    }

}




