package com.example.demo.production.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.model.EmptyLocationModel;
import com.example.demo.production.model.MotorDetailModel;
import com.example.demo.production.model.ProdProcessModel;
import com.example.demo.production.model.planMotorModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.Map;


@Mapper
public interface ProdProcessMapper extends BaseMapper<ProdProcessModel> {

    IPage<ProdProcessModel> queryProdProcessList(Page<ProdProcessModel> page,
                                                 @Param("search") String search,
                                                 @Param("prodNumber") String prodNumber,
                                                 @Param("deptName") String deptName,
                                                 @Param("clientName") String clientName,
                                                 @Param("orderState") String orderState,
                                                 @Param("needDelitimeStart") String needDelitimeStart,
                                                 @Param("needDelitimeEnd") String needDelitimeEnd);

    IPage<ProdProcessModel> queryProdMissionList(Page<ProdProcessModel> page,
                                                 @Param("search") String search,
                                                 @Param("prodNumber") String prodNumber,
                                                 @Param("deptName") String deptName,
                                                 @Param("clientName") String clientName,
                                                 @Param("orderState") String orderState,
                                                 @Param("missState") String missState);

    @DS("slave1")
    IPage<EmptyLocationModel> getEmptyLocation(Page<EmptyLocationModel> page,@Param("search") String search);

    ProdProcessModel findProdProcessInfo(String id);

    boolean receiveProcess(Map<String, String> params);

    boolean submitProcessZj(Map<String, String> params);

    boolean submitProcessWg(Map<String, String> params);

    IPage<planMotorModel> getprepMatedetail(Page<planMotorModel> page, @Param("batchNumber") String batchNumber , @Param("procName") String procName);

    @DS("slave1")
    int insertRdrecord10(Map<String, String> params);

    @DS("slave1")
    int insertRdrecords10(Map<String, String> params);




}
