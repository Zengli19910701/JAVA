package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsProPause;
import com.example.demo.station.model.WsProPauseModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsProPauseMapper extends BaseMapper<WsProPause> {
    //任务暂停恢复信息列表
    IPage<WsProPauseModel> getProPauseList(Page<WsProPauseModel> page, @Param("search") String search);
}
