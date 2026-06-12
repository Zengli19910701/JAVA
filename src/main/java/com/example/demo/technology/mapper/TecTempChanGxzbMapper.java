package com.example.demo.technology.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.technology.entity.TecTempChanGxzb;
import com.example.demo.technology.model.TecTempChanGxzbModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TecTempChanGxzbMapper extends BaseMapper<TecTempChanGxzb> {

    //返回临时工艺变更
    IPage<TecTempChanGxzbModel> getTempChangeGxzbList(Page<TecTempChanGxzbModel> page, @Param("search") String search, @Param("parentid") String parentid);

}
