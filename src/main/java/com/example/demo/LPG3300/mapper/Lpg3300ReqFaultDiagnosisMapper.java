package com.example.demo.LPG3300.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300ReqFaultDiagnosis;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.LPG3300.model.Lpg3300ReqFaultDiagnosisModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
* @author admin
* @description 针对表【LPG3300_REQ_FAULT_DIAGNOSIS(远程专家诊断:故障诊断请求)】的数据库操作Mapper
* @createDate 2024-07-25 16:30:20
* @Entity com.example.demo.LPG3300.entity.Lpg3300ReqFaultDiagnosis
*/
@Mapper
public interface Lpg3300ReqFaultDiagnosisMapper extends BaseMapper<Lpg3300ReqFaultDiagnosis> {

    IPage<Lpg3300ReqFaultDiagnosisModel> getList(Page<Lpg3300ReqFaultDiagnosisModel> page,
                                                 @Param("stime")String stime,
                                                 @Param("etime")String etime,
                                                 @Param("devtype")String devtype);
}




