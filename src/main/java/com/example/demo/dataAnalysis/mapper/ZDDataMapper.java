package com.example.demo.dataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.dataAnalysis.entity.ZDData;
import com.example.demo.dataAnalysis.model.ZDDataModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ZDDataMapper extends BaseMapper<ZDData> {
    IPage<ZDDataModel> getLastWeekData(Page<ZDDataModel> page, @Param("ts") String ts);
}
