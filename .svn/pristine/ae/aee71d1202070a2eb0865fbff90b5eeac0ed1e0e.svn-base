package com.example.demo.LPG3300.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.LPG3300.entity.Lpg3300cjdr01;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.LPG3300.model.Lpg3300cjdr01Model;
import com.example.demo.LPG3300.model.Lpg3300djzt01Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
* @author admin
* @description 针对表【LPG3300CJDR01】的数据库操作Mapper
* @createDate 2024-07-19 16:01:14
* @Entity com.example.demo.LPG3300.entity.Lpg3300cjdr01
*/
@Mapper
public interface Lpg3300cjdr01Mapper extends BaseMapper<Lpg3300cjdr01> {
    IPage<Lpg3300cjdr01Model> getHistoryList(Page<Lpg3300cjdr01Model> page,
                                             @Param("stime")String stime,
                                             @Param("etime")String etime);

}




