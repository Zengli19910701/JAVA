package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasProcessType;
import com.example.demo.basic.model.BasProcessTypeModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasProcessTypeMapper extends BaseMapper<BasProcessType> {
    //  工序分类信息列表
    IPage<BasProcessTypeModel> queryBasProcessTypeList(Page<BasProcessTypeModel> page, @Param("search") String search);
}
