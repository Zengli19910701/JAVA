package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.MotorDetail;
import com.example.demo.production.model.MotorDetailModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface MotorDetailService extends IBaseService<MotorDetail> {

    IPage<MotorDetailModel> getMotorDetailList(Page<MotorDetailModel> page, String batchNumber, String inStorageFlag, String search);

}