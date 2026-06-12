package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.MotorDetail;
import com.example.demo.production.mapper.MotorDetailMapper;
import com.example.demo.production.model.MotorDetailModel;
import com.example.demo.production.service.MotorDetailService;
import org.springframework.stereotype.Service;


@Service
public class MotorDetailServiceImpl extends BaseServiceImpl<MotorDetailMapper, MotorDetail> implements MotorDetailService {

    public IPage<MotorDetailModel> getMotorDetailList(Page<MotorDetailModel> page, String batchNumber, String inStorageFlag, String search) {
        return baseMapper.getMotorDetailList(page, batchNumber, inStorageFlag, search);
    }

}
