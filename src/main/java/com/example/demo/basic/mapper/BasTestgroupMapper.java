package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasTestgroup;
import com.example.demo.basic.model.BasTestgroupModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasTestgroupMapper extends BaseMapper<BasTestgroup> {

    //检验组信息列表
    IPage<BasTestgroupModel> queryBasTestgroupList(Page<BasTestgroupModel> page, @Param("search") String search);
}