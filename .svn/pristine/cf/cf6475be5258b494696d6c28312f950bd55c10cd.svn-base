package com.example.demo.LPG3300.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.LPG3300.entity.Lpg3300RepFaultDiagnosis;
import com.example.demo.LPG3300.model.Lpg3300RepFaultDiagnosisModel;
import com.example.demo.LPG3300.service.Lpg3300RepFaultDiagnosisService;
import com.example.demo.LPG3300.mapper.Lpg3300RepFaultDiagnosisMapper;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
* @author admin
* @description 针对表【LPG3300_REP_FAULT_DIAGNOSIS(远程专家诊断)】的数据库操作Service实现
* @createDate 2024-07-30 15:22:59
*/
@Service
public class Lpg3300RepFaultDiagnosisServiceImpl extends ServiceImpl<Lpg3300RepFaultDiagnosisMapper, Lpg3300RepFaultDiagnosis>
    implements Lpg3300RepFaultDiagnosisService{
    @Override
    public IPage<Lpg3300RepFaultDiagnosisModel> getList(Page<Lpg3300RepFaultDiagnosisModel> page,
                                                 String stime,
                                                 String etime,
                                                 String devtype,
                                                 String expert){
        return baseMapper.getList(page,stime,etime,devtype,expert);
    }

    //@Override
//    public Integer saveReply(String replyId, String requestId, String replyType, Long ts,
//                      String devId, String devModelId, String devType, String expertName, String phenomenon){
//
//        return baseMapper.saveReply(replyId,requestId,replyType,ts,devId,devModelId,devType,expertName,phenomenon);
//    }

}




