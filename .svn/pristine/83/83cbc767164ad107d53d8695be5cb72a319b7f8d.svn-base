package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsWorkChangeLL;
import com.example.demo.station.model.WsWorkChangeLLModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WsWorkChangeLLMapper extends BaseMapper<WsWorkChangeLL> {
    //  交接班记录信息列表
    IPage<WsWorkChangeLLModel> getWorkChangeList(Page<WsWorkChangeLLModel> page, @Param("search") String search);

    //获取设备班次未结束数量
    int getDevOkNUM(@Param("gfid") String gfid);

    //批量更新交接班记录2的下班时间
    int upWorkChangeLs(@Param("laId") String laId);

    //批量更新交接班记录2的状态
    int upWorkChangeLTypeBylaid(@Param("laId") String laId);

}
