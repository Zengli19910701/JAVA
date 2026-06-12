package com.example.demo.BC7500.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.BC7500.entity.Bc7500RepFaultDiagnosis;
import com.example.demo.BC7500.model.Bc7500RepFaultDiagnosisModel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface Bc7500RepFaultDiagnosisMapper extends BaseMapper<Bc7500RepFaultDiagnosis> {

    IPage<Bc7500RepFaultDiagnosisModel> getList(Page<Bc7500RepFaultDiagnosisModel> page, String stime, String etime, String devtype, String expert);
}




