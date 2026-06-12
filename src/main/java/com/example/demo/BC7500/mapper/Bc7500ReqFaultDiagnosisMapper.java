package com.example.demo.BC7500.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.BC7500.entity.Bc7500ReqFaultDiagnosis;
import com.example.demo.BC7500.model.Bc7500ReqFaultDiagnosisModel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface Bc7500ReqFaultDiagnosisMapper extends BaseMapper<Bc7500ReqFaultDiagnosis> {

    IPage<Bc7500ReqFaultDiagnosisModel> getList(Page<Bc7500ReqFaultDiagnosisModel> page, String stime, String etime, String devtype);
}




