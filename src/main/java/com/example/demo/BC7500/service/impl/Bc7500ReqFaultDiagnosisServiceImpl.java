package com.example.demo.BC7500.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.BC7500.entity.Bc7500ReqFaultDiagnosis;
import com.example.demo.BC7500.mapper.Bc7500ReqFaultDiagnosisMapper;
import com.example.demo.BC7500.model.Bc7500ReqFaultDiagnosisModel;
import com.example.demo.BC7500.service.Bc7500ReqFaultDiagnosisService;
import org.springframework.stereotype.Service;

@Service
public class Bc7500ReqFaultDiagnosisServiceImpl extends ServiceImpl<Bc7500ReqFaultDiagnosisMapper, Bc7500ReqFaultDiagnosis>
    implements Bc7500ReqFaultDiagnosisService{
    @Override
    public IPage<Bc7500ReqFaultDiagnosisModel> getList(Page<Bc7500ReqFaultDiagnosisModel> page, String stime, String etime, String devtype){
        return baseMapper.getList(page,stime,etime,devtype);
    }

}




