package com.example.demo.production.service;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.model.MotorDetailModel;
import com.example.demo.production.model.ProdProcessModel;
import com.example.demo.production.model.planMotorModel;
import com.example.demo.production.model.EmptyLocationModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Transactional
public interface ProdProcessService extends IBaseService<ProdProcessModel> {

    IPage<ProdProcessModel> queryProdProcessList(Page<ProdProcessModel> page, String search,String prodNumber,String deptName,String clientName,String orderState,String needDelitimeStart,String needDelitimeEnd);

    IPage<ProdProcessModel> queryProdMissionList(Page<ProdProcessModel> page, String search,String prodNumber,String deptName,String clientName,String orderState,String missState);


    ProdProcessModel findProdProcessInfo(String id);

    boolean receiveProcess(Map<String, String> params);

    boolean submitProcessZj(Map<String, String> params);

    boolean submitProcessWg(Map<String, String> params);

    IPage<planMotorModel>  getprepMatedetail(Page<planMotorModel> page, String batchNumber , String procName);

    @DS("slave1")
    IPage<EmptyLocationModel> getEmptyLocation(Page<EmptyLocationModel> page, String search);

    @DS("slave1")
    int insertRdrecord10(Map<String, String> params);

    @DS("slave1")
    int insertRdrecords10(Map<String, String> params);


}