package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsProDev;
import com.example.demo.station.model.WsProDevModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsProDevMapper  extends BaseMapper<WsProDev> {
    //工序设备领工信息列表
    IPage<WsProDevModel> getProDevList(Page<WsProDevModel> page, @Param("search") String search);
}
