package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH419;
import com.example.demo.cargoDataAnalysis.model.RdNH419Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH419Mapper extends BaseMapper<RdNH419> {
    // 历史数据查询
    IPage<RdNH419Model> getRDList(Page<RdNH419Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
