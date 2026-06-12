package com.example.demo.BC7500.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.BC7500.entity.Bc7500ReqFaultDiagnosis;
import com.example.demo.BC7500.model.Bc7500ReqFaultDiagnosisModel;

import javax.transaction.Transactional;

@Transactional
public interface Bc7500ReqFaultDiagnosisService extends IService<Bc7500ReqFaultDiagnosis> {

    IPage<Bc7500ReqFaultDiagnosisModel> getList(Page<Bc7500ReqFaultDiagnosisModel> page, String stime, String etime, String devtype);
}
