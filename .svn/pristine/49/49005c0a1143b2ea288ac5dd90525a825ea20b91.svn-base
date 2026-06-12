package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH432;
import com.example.demo.cargoDataAnalysis.model.RdNH432Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH432Mapper extends BaseMapper<RdNH432> {
    // 历史数据查询
    IPage<RdNH432Model> getRDList(Page<RdNH432Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
