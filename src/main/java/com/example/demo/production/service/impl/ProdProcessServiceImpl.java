package com.example.demo.production.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.mapper.ProdProcessMapper;
import com.example.demo.production.model.*;
import com.example.demo.production.service.ProdProcessService;
import org.springframework.stereotype.Service;

import java.util.Map;


@Service
public class ProdProcessServiceImpl extends BaseServiceImpl<ProdProcessMapper, ProdProcessModel> implements ProdProcessService {


    public IPage<ProdProcessModel> queryProdProcessList(Page<ProdProcessModel> page, String search,String prodNumber,String deptName,String clientName,String orderState,String needDelitimeStart,String needDelitimeEnd) {
        return baseMapper.queryProdProcessList(page, search, prodNumber, deptName, clientName, orderState, needDelitimeStart, needDelitimeEnd);
    }

    public IPage<ProdProcessModel> queryProdMissionList(Page<ProdProcessModel> page, String search,String prodNumber,String deptName,String clientName,String orderState,String missState) {
        return baseMapper.queryProdMissionList(page, search, prodNumber, deptName, clientName, orderState, missState);
    }

    @DS("slave1")
    public IPage<EmptyLocationModel> getEmptyLocation(Page<EmptyLocationModel> page, String search) {
        return baseMapper.getEmptyLocation(page, search);
    }

    public ProdProcessModel findProdProcessInfo(String id) {

        return baseMapper.findProdProcessInfo(id);
    }

    public boolean receiveProcess(Map<String, String> params) {

        return baseMapper.receiveProcess(params);
    }

    public boolean submitProcessZj(Map<String, String> params) {

        return baseMapper.submitProcessZj(params);
    }

    public boolean submitProcessWg(Map<String, String> params) {

        return baseMapper.submitProcessWg(params);
    }

    public IPage<planMotorModel>  getprepMatedetail(Page<planMotorModel> page, String batchNumber , String procName) {

        return baseMapper.getprepMatedetail(page,batchNumber,procName);
    }

    @DS("slave1")
    public int insertRdrecord10(Map<String, String> params) {

        return baseMapper.insertRdrecord10(params);
    }
    @DS("slave1")
    public int insertRdrecords10(Map<String, String> params) {

        return baseMapper.insertRdrecords10(params);
    }

}
