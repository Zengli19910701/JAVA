package com.example.demo.LPG3300.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300djzt02;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import com.example.demo.LPG3300.model.Lpg3300djzt02Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
* @author admin
* @description 针对表【LPG3300DJZT02】的数据库操作Mapper
* @createDate 2024-07-19 16:00:53
* @Entity com.example.demo.LPG3300.entity.Lpg3300djzt02
*/
@Mapper
public interface Lpg3300djzt02Mapper extends BaseMapper<Lpg3300djzt02> {
    IPage<Lpg3300djzt02Model> getHistoryList(Page<Lpg3300djzt02Model> page,
                                             @Param("stime")String stime,
                                             @Param("etime")String etime);

}




