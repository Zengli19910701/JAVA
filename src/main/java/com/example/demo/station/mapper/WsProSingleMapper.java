package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsProSingle;
import com.example.demo.station.model.WsProSingleModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsProSingleMapper extends BaseMapper<WsProSingle> {
    //派工单件信息列表
    IPage<WsProSingleModel> getProSingleList(Page<WsProSingleModel> page, @Param("search") String search);
}
