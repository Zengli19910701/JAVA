package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasSymbols;
import com.example.demo.basic.mapper.BasSymbolsMapper;
import com.example.demo.basic.model.BasSymbolsModel;
import com.example.demo.basic.service.BasSymbolsService;
import org.springframework.stereotype.Service;

@Service
public class BasSymbolsServiceImpl extends BaseServiceImpl<BasSymbolsMapper, BasSymbols> implements BasSymbolsService {
    @Override
    public IPage<BasSymbolsModel> getSymbolsList(Page<BasSymbolsModel> page, String search) {
        return baseMapper.getSymbolsList(page,search);
    }
}
