package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.model.BasProjectModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasProjectMapper extends BaseMapper<BasProject> {
    //  所有项目信息列表
    IPage<BasProjectModel> queryBasProjectList(Page<BasProjectModel> page, @Param("search") String search);

    //  非MES上线项目信息列表
    IPage<BasProjectModel> getUnMESProjectList(Page<BasProjectModel> page, @Param("search") String search);

}
