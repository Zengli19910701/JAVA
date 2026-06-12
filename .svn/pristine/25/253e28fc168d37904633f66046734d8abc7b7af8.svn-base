package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsProRep;
import com.example.demo.station.model.WsProRepModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsProRepMapper extends BaseMapper<WsProRep> {
    //报工单列表
    IPage<WsProRepModel> getProRepList(Page<WsProRepModel> page, @Param("search") String search);
}
