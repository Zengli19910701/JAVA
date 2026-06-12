package com.example.demo.LPG3300.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.LPG3300.entity.Lpg3300ReqFaultDiagnosis;
import com.example.demo.LPG3300.model.Lpg3300ReqFaultDiagnosisModel;

import javax.transaction.Transactional;

/**
* @author admin
* @description 针对表【LPG3300_REQ_FAULT_DIAGNOSIS(远程专家诊断:故障诊断请求)】的数据库操作Service
* @createDate 2024-07-25 16:30:20
*/

@Transactional
public interface Lpg3300ReqFaultDiagnosisService extends IService<Lpg3300ReqFaultDiagnosis> {
    IPage<Lpg3300ReqFaultDiagnosisModel> getList(Page<Lpg3300ReqFaultDiagnosisModel> page,
                                                 String stime,
                                                 String etime,
                                                 String devtype);
}
