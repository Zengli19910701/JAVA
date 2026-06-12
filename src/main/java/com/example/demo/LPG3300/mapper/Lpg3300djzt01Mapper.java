package com.example.demo.LPG3300.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300djzt01;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.LPG3300.model.Lpg3300devAlarmInfoModel;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface Lpg3300djzt01Mapper extends BaseMapper<Lpg3300djzt01> {
    IPage<Lpg3300djzt01Model> getHistoryList(Page<Lpg3300djzt01Model> page,
                                              @Param("stime")String stime,
                                              @Param("etime")String etime);

}




