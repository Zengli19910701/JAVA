package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH423;
import com.example.demo.cargoDataAnalysis.model.RdNH423Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH423Mapper extends BaseMapper<RdNH423> {
    // 历史数据查询
    IPage<RdNH423Model> getRDList(Page<RdNH423Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
