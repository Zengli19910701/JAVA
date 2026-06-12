package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasTestgroup;
import com.example.demo.basic.mapper.BasTestgroupMapper;
import com.example.demo.basic.model.BasTestgroupModel;
import com.example.demo.basic.service.BasTestgroupService;
import org.springframework.stereotype.Service;

@Service
public class BasTestgroupServiceImpl extends BaseServiceImpl<BasTestgroupMapper, BasTestgroup> implements BasTestgroupService {
    //检验组信息列表
    public IPage<BasTestgroupModel> queryBasTestgroupList(Page<BasTestgroupModel> page, String search)
    {
        return baseMapper.queryBasTestgroupList(page, search);
    }

}
