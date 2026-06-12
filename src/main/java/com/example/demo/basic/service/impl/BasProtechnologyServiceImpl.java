package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasProtechnology;
import com.example.demo.basic.mapper.BasProtechnologyMapper;
import com.example.demo.basic.model.BasProtechnologyModel;
import com.example.demo.basic.service.BasProtechnologyService;
import org.springframework.stereotype.Service;

@Service
public class BasProtechnologyServiceImpl extends BaseServiceImpl<BasProtechnologyMapper,
        BasProtechnology> implements BasProtechnologyService {
    @Override
    public IPage<BasProtechnologyModel> getProtechnologyList(Page<BasProtechnologyModel> page, String search) {
        return baseMapper.getProtechnologyList(page,search);
    }
}
