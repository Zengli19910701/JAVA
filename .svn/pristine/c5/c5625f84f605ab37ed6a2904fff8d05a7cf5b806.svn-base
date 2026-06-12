package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.mapper.BasProcessMapper;
import com.example.demo.basic.model.BasProcessModel;
import com.example.demo.basic.service.BasProcessService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BasProcessServiceImpl extends BaseServiceImpl<BasProcessMapper, BasProcess> implements BasProcessService {
    //  工序信息列表
    public IPage<BasProcessModel> queryBasProcessList(Page<BasProcessModel> page, String search){
        return baseMapper.queryBasProcessList(page, search);
    }

    @Override
    public List<BasProcess> getAllProcess() {
        return baseMapper.getAllProcess();
    }

    @Override
    public String getMcByNum(String num) {
        return baseMapper.getMcByNum(num);
    }
}
