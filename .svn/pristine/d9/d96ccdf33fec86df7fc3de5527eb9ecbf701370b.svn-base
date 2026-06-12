package com.example.demo.LPG3300.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.LPG3300.entity.Lpg3300djzt01;
import com.example.demo.LPG3300.model.Lpg3300devAlarmInfoModel;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import com.example.demo.LPG3300.service.Lpg3300djzt01Service;
import com.example.demo.LPG3300.mapper.Lpg3300djzt01Mapper;
import org.springframework.stereotype.Service;

@Service
public class Lpg3300djzt01ServiceImpl extends ServiceImpl<Lpg3300djzt01Mapper, Lpg3300djzt01> implements Lpg3300djzt01Service{
    @Override
    public IPage<Lpg3300djzt01Model> getHistoryList(Page<Lpg3300djzt01Model> page, String stime, String etime){
        return baseMapper.getHistoryList(page,stime,etime);
    }
}




