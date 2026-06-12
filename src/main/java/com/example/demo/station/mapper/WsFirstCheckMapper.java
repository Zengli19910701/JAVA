package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsFirstCheck;
import com.example.demo.station.model.WsFirstCheckModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsFirstCheckMapper extends BaseMapper<WsFirstCheck> {
    //首检自检表列表
    IPage<WsFirstCheckModel> getFirstCheckList(Page<WsFirstCheckModel> page, @Param("search") String search);
}
