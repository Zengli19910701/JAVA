package com.example.demo.LPG3300.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.LPG3300.entity.Lpg3300ReqFaultDiagnosis;
import com.example.demo.LPG3300.model.Lpg3300ReqFaultDiagnosisModel;
import com.example.demo.LPG3300.service.Lpg3300ReqFaultDiagnosisService;
import com.example.demo.LPG3300.mapper.Lpg3300ReqFaultDiagnosisMapper;
import org.springframework.stereotype.Service;

/**
* @author admin
* @description 针对表【LPG3300_REQ_FAULT_DIAGNOSIS(远程专家诊断:故障诊断请求)】的数据库操作Service实现
* @createDate 2024-07-25 16:30:20
*/
@Service
public class Lpg3300ReqFaultDiagnosisServiceImpl extends ServiceImpl<Lpg3300ReqFaultDiagnosisMapper, Lpg3300ReqFaultDiagnosis>
    implements Lpg3300ReqFaultDiagnosisService{
    @Override
    public IPage<Lpg3300ReqFaultDiagnosisModel> getList(Page<Lpg3300ReqFaultDiagnosisModel> page,
                                                 String stime,
                                                 String etime,
                                                 String devtype){
        return baseMapper.getList(page,stime,etime,devtype);
    }

}




