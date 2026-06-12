package com.example.demo.equipmentmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.equipmentmanage.entity.xtjs;
import com.example.demo.equipmentmanage.mapper.xtjsMapper;
import com.example.demo.equipmentmanage.model.xtjsModel;
import com.example.demo.equipmentmanage.service.xtjsService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class xtjsServiceImpl extends BaseServiceImpl<xtjsMapper, xtjs> implements xtjsService {
    //  系统计算的上月工时统计信息
    public IPage<xtjsModel> queryXTJSList(Page<xtjsModel> page, xtjsModel search){
        return baseMapper.queryXTJSList(page, search);
    }
}
