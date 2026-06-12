package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH426YWB;
import com.example.demo.cargoDataAnalysis.model.RdNH426YWBModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH426YWBMapper extends BaseMapper<RdNH426YWB> {
    // 历史数据查询
    IPage<RdNH426YWBModel> getRDList(Page<RdNH426YWBModel> page, @Param("stime") String stime, @Param("etime") String etime);
}
