package com.example.demo.BC7500.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.BC7500.entity.Bc7500RepFaultDiagnosis;
import com.example.demo.BC7500.model.Bc7500RepFaultDiagnosisModel;

import javax.transaction.Transactional;

@Transactional
public interface Bc7500RepFaultDiagnosisService extends IService<Bc7500RepFaultDiagnosis> {

    IPage<Bc7500RepFaultDiagnosisModel> getList(Page<Bc7500RepFaultDiagnosisModel> page, String stime, String etime, String devtype, String expert);
}
