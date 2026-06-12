package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsCheckModInfo;
import com.example.demo.station.model.WsCheckModInfoModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsCheckModInfoMapper extends BaseMapper<WsCheckModInfo> {
    //  工序检验模板详细信息表列表
    IPage<WsCheckModInfoModel> getCheckModInfoList(Page<WsCheckModInfoModel> page, @Param("search") String search);
}
