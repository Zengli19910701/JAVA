package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH426LLJ;
import com.example.demo.cargoDataAnalysis.model.RdNH426LLJModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH426LLJMapper extends BaseMapper<RdNH426LLJ> {
    // 历史数据查询
    IPage<RdNH426LLJModel> getRDList(Page<RdNH426LLJModel> page, @Param("stime") String stime, @Param("etime") String etime);
}
