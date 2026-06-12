package com.example.demo.BC7500.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.BC7500.entity.Bc7500DevAlarmInfo;
import com.example.demo.BC7500.mapper.Bc7500DevAlarmInfoMapper;
import com.example.demo.BC7500.model.Bc7500DevAlarmInfoModel;
import com.example.demo.BC7500.service.Bc7500DevAlarmInfoService;
import org.springframework.stereotype.Service;

@Service
public class Bc7500DevAlarmInfoServiceImpl extends ServiceImpl<Bc7500DevAlarmInfoMapper, Bc7500DevAlarmInfo>
    implements Bc7500DevAlarmInfoService{
    @Override
    public IPage<Bc7500DevAlarmInfoModel> getSAList(Page<Bc7500DevAlarmInfoModel> page, String stime, String etime, String devname){
        return baseMapper.getSAList(page,stime,etime,devname);
    }
    @Override
    public IPage<Bc7500DevAlarmInfoModel> getMAList(Page<Bc7500DevAlarmInfoModel> page, String stime, String etime){
        return baseMapper.getMAList(page,stime,etime);
    }
}




