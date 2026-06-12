package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH422;
import com.example.demo.cargoDataAnalysis.model.RdNH422Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH422Mapper extends BaseMapper<RdNH422> {
    // 历史数据查询
    IPage<RdNH422Model> getRDList(Page<RdNH422Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
