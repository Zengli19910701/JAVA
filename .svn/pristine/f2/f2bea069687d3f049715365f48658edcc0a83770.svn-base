package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.model.BasProcessModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasProcessMapper extends BaseMapper<BasProcess> {
    //  工序信息列表
    IPage<BasProcessModel> queryBasProcessList(Page<BasProcessModel> page, @Param("search") String search);

    //  所有工序信息列表
    List<BasProcess> getAllProcess();

    //根据工序编码获取工序名称
    String getMcByNum(@Param("num") String num);

}
