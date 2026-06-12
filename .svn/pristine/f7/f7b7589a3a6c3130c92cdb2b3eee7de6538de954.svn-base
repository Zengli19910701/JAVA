package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH418;
import com.example.demo.cargoDataAnalysis.model.RdNH418Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH418Mapper extends BaseMapper<RdNH418> {
    // 历史数据查询
    IPage<RdNH418Model> getRDList(Page<RdNH418Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
