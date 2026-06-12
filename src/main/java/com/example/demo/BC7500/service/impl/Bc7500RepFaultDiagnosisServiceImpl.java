package com.example.demo.BC7500.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.BC7500.entity.Bc7500RepFaultDiagnosis;
import com.example.demo.BC7500.mapper.Bc7500RepFaultDiagnosisMapper;
import com.example.demo.BC7500.model.Bc7500RepFaultDiagnosisModel;
import com.example.demo.BC7500.service.Bc7500RepFaultDiagnosisService;
import org.springframework.stereotype.Service;

@Service
public class Bc7500RepFaultDiagnosisServiceImpl extends ServiceImpl<Bc7500RepFaultDiagnosisMapper, Bc7500RepFaultDiagnosis>
    implements Bc7500RepFaultDiagnosisService{
    @Override
    public IPage<Bc7500RepFaultDiagnosisModel> getList(Page<Bc7500RepFaultDiagnosisModel> page, String stime, String etime, String devtype, String expert){
        return baseMapper.getList(page,stime,etime,devtype,expert);
    }
}




