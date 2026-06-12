package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.MotorDetail;
import com.example.demo.production.model.MotorDetailModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface MotorDetailMapper extends BaseMapper<MotorDetail> {

    IPage<MotorDetailModel> getMotorDetailList(Page<MotorDetailModel> page,
                                               @Param("batchNumber") String batchNumber,
                                               @Param("inStorageFlag") String inStorageFlag,
                                               @Param("search") String search);


}
