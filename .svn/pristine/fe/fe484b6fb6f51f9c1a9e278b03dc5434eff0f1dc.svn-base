package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.mapper.BasProjectMapper;
import com.example.demo.basic.model.BasProjectModel;
import com.example.demo.basic.service.BasProjectService;
import org.springframework.stereotype.Service;

@Service
public class BasProjectServiceImpl extends BaseServiceImpl<BasProjectMapper, BasProject> implements BasProjectService {

     //  项目信息列表
     public IPage<BasProjectModel> queryBasProjectList(Page<BasProjectModel> page, String search)
    {
        return baseMapper.queryBasProjectList(page, search);
    }

    @Override
    public IPage<BasProjectModel> getUnMESProjectList(Page<BasProjectModel> page, String search) {
        return baseMapper.getUnMESProjectList(page,search);
    }
}
