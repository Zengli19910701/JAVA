package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH426XH;
import com.example.demo.cargoDataAnalysis.model.RdNH426XHModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH426XHMapper   extends BaseMapper<RdNH426XH> {
    // 历史数据查询
    IPage<RdNH426XHModel> getRDList(Page<RdNH426XHModel> page, @Param("stime") String stime, @Param("etime") String etime);
}
