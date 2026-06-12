package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.station.entity.WsWorkChange;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsWorkChangeMapper extends BaseMapper<WsWorkChange> {
    //批量更新交接班记录的下班时间
    int upWorkChanges(@Param("gfId") String gfId);


    //根据派工任务Id获取交接班记录2，反写到交接班记录表中
    void insWorkChangesByLaid(@Param("laId") String laId);
}
