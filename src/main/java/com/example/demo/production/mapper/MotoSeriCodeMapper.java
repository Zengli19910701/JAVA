package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.MotoSeriCode;
import com.example.demo.production.model.MotoSeriCodeModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface MotoSeriCodeMapper extends BaseMapper<MotoSeriCode> {

    IPage<MotoSeriCodeModel> getMotoSeriCodeList(Page<MotoSeriCodeModel> page,@Param("search") String search);


}
