package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasSymbols;
import com.example.demo.basic.model.BasSymbolsModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasSymbolsMapper  extends BaseMapper<BasSymbols> {
    //  特殊符号列表
    IPage<BasSymbolsModel> getSymbolsList(Page<BasSymbolsModel> page, @Param("search") String search);
}
