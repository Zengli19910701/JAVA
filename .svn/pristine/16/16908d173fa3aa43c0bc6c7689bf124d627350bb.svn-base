package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsDevChange;
import com.example.demo.station.model.WsDevChangeModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsDevChangeMapper extends BaseMapper<WsDevChange> {
    //  设备交接班信息列表
    IPage<WsDevChangeModel> getDevChangeList(Page<WsDevChangeModel> page, @Param("search") String search);

    //获取最大班次Id
    String getMaxIdByma(@Param("ma") String ma);
}
