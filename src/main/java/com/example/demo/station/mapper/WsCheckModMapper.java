package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsCheckMod;
import com.example.demo.station.model.WsCheckModModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsCheckModMapper extends BaseMapper<WsCheckMod> {
    //  工序检验模板主表列表
    IPage<WsCheckModModel> getCheckModList(Page<WsCheckModModel> page, @Param("search") String search);
}
