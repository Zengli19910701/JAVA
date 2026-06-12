package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.cargoDataAnalysis.entity.RdNH424;
import com.example.demo.cargoDataAnalysis.model.RdNH424Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

@Mapper
public interface RdNH424Mapper extends BaseMapper<RdNH424> {
    // 历史数据查询
    IPage<RdNH424Model> getRDList(Page<RdNH424Model> page, @Param("stime") String stime, @Param("etime") String etime);

    //向slave1库写数据
    void insertDt(@Param("rd") RdNH424 rd);
}
