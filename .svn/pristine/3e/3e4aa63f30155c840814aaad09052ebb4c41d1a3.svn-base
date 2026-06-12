package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH421;
import com.example.demo.cargoDataAnalysis.model.RdNH421Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH421Mapper extends BaseMapper<RdNH421> {
    // 历史数据查询
    IPage<RdNH421Model> getRDList(Page<RdNH421Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
