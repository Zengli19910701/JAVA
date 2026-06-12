package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.model.ProcessToolsModel;
import com.example.demo.production.entity.ProcessTools;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ProcessToolsMapper extends BaseMapper<ProcessTools> {
    //根据派工任务单号获取该任务的刀工具信息
    IPage<ProcessToolsModel> getToolsListBySmId(Page<ProcessToolsModel> page, @Param("smid") String smid);
    }
