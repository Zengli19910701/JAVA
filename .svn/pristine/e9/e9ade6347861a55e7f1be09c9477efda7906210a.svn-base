package com.example.demo.technology.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.example.demo.technology.mapper.TechnologyManagementMapper;
import com.example.demo.technology.model.TechnologyManagementProcessModel;
import com.example.demo.technology.service.ITechnologyManagementService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description: 工艺编制  BIZ_ERP_ORDER
 * @Author: jeecg-boot
 * @Date:   2020-02-11
 * @Version: V1.0
 */
@Service
public class TechnologyManagementServiceImpl extends ServiceImpl<TechnologyManagementMapper ,TechnologyManagementProcessModel> implements ITechnologyManagementService {


    @Override
    public List<TechnologyManagementProcessModel> selectTec(String boomId) {
        return baseMapper.selectTec(boomId);
    }


}