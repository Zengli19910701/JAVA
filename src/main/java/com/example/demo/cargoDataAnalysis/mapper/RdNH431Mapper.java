package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH431;
import com.example.demo.cargoDataAnalysis.model.RdNH431Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH431Mapper  extends BaseMapper<RdNH431> {
    // 历史数据查询
    IPage<RdNH431Model> getRDList(Page<RdNH431Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
