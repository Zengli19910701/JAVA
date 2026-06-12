package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH426YWA;
import com.example.demo.cargoDataAnalysis.model.RdNH426YWAModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH426YWAMapper extends BaseMapper<RdNH426YWA> {
    // 历史数据查询
    IPage<RdNH426YWAModel> getRDList(Page<RdNH426YWAModel> page, @Param("stime") String stime, @Param("etime") String etime);
}
