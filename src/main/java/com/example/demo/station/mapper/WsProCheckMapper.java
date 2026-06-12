package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WsProCheck;
import com.example.demo.station.model.WsProCheckModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface WsProCheckMapper   extends BaseMapper<WsProCheck> {
    //工序报检信息列表
    IPage<WsProCheckModel> getProCheckList(Page<WsProCheckModel> page, @Param("search") String search);

    //获取该单件该工序的自检合格数
    int getHGCountByBsId(@Param("bsid") String bsid);

    //--获取该单件该工序的未检数
    int getUnCheckCountByBsId(@Param("bsid") String bsid);

    //首检界面数据
    List<Map<String, Object>> getFirstCheckList(@Param("laid") String laid, @Param("osid") String osid);
}
