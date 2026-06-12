package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasParts;
import com.example.demo.basic.model.BasPartsModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasPartsMapper extends BaseMapper<BasParts>{
    //  零部件信息列表
    IPage<BasPartsModel> queryBasPartsList(Page<BasPartsModel> page, @Param("search") String search);
}
