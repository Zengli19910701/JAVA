package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.RdNH426SJB;
import com.example.demo.cargoDataAnalysis.model.RdNH426SJBModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RdNH426SJBMapper  extends BaseMapper<RdNH426SJB> {
    // 历史数据查询
    IPage<RdNH426SJBModel> getRDList(Page<RdNH426SJBModel> page, @Param("stime") String stime, @Param("etime") String etime);
}
