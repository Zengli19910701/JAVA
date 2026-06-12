package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH426ZJ;
import com.example.demo.cargoDataAnalysis.model.RdNH426ZJModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH426ZJMapper extends BaseMapper<RdNH426ZJ> {
    // 历史数据查询
    IPage<RdNH426ZJModel> getRDList(Page<RdNH426ZJModel> page, @Param("stime") String stime, @Param("etime") String etime);
}
