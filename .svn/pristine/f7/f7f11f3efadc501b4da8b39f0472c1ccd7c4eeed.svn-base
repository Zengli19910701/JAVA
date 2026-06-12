package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasProtechnology;
import com.example.demo.basic.model.BasProtechnologyModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasProtechnologyMapper extends BaseMapper<BasProtechnology> {
    //  项目信息列表
    IPage<BasProtechnologyModel> getProtechnologyList(Page<BasProtechnologyModel> page, @Param("search") String search);
}
