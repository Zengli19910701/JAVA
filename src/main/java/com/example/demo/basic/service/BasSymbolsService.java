package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasSymbols;
import com.example.demo.basic.model.BasSymbolsModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasSymbolsService extends IBaseService<BasSymbols> {
    //  特殊符号列表
    IPage<BasSymbolsModel> getSymbolsList(Page<BasSymbolsModel> page,  String search);
}
