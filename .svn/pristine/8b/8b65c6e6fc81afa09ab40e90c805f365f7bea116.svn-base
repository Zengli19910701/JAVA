package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH426FM;
import com.example.demo.cargoDataAnalysis.model.RdNH426FMModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH426FMMapper extends BaseMapper<RdNH426FM> {
    // 历史数据查询
    IPage<RdNH426FMModel> getRDList(Page<RdNH426FMModel> page, @Param("stime") String stime, @Param("etime") String etime);
}
