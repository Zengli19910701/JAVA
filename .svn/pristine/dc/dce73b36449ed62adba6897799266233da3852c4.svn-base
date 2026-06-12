package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH420;
import com.example.demo.cargoDataAnalysis.model.RdNH420Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH420Mapper extends BaseMapper<RdNH420> {
    // 历史数据查询
    IPage<RdNH420Model> getRDList(Page<RdNH420Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
