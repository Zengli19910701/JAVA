package com.example.demo.LPG3300.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300RepFaultDiagnosis;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.LPG3300.model.Lpg3300RepFaultDiagnosisModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

/**
* @author admin
* @description 针对表【LPG3300_REP_FAULT_DIAGNOSIS(远程专家诊断)】的数据库操作Mapper
* @createDate 2024-07-30 15:22:59
* @Entity com.example.demo.LPG3300.entity.Lpg3300RepFaultDiagnosis
*/
@Mapper
public interface Lpg3300RepFaultDiagnosisMapper extends BaseMapper<Lpg3300RepFaultDiagnosis> {

    IPage<Lpg3300RepFaultDiagnosisModel> getList(Page<Lpg3300RepFaultDiagnosisModel> page,
                                                 String stime,
                                                 String etime,
                                                 String devtype,
                                                 String expert);


//    Integer saveReply(String replyId, String requestId, String replyType, Long ts,
//                      String devId, String devModelId, String devType, String expertName, String phenomenon);
}




