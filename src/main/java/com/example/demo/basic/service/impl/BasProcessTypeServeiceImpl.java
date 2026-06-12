package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasProcessType;
import com.example.demo.basic.mapper.BasProcessTypeMapper;
import com.example.demo.basic.model.BasProcessTypeModel;
import com.example.demo.basic.service.BasProcessTypeServeice;
import org.springframework.stereotype.Service;

@Service
public class BasProcessTypeServeiceImpl  extends BaseServiceImpl<BasProcessTypeMapper,
        BasProcessType> implements BasProcessTypeServeice {
    @Override
    public IPage<BasProcessTypeModel> queryBasProcessTypeList(Page<BasProcessTypeModel> page, String search) {
        return baseMapper.queryBasProcessTypeList(page,search);
    }
}
