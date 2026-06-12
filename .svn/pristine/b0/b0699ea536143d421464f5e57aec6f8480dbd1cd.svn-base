package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.Alarm426;
import com.example.demo.cargoDataAnalysis.model.Alarm426Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface Alarm426Mapper extends BaseMapper<Alarm426> {
    // 所有报警数据查询
    IPage<Alarm426Model> getRDList(Page<Alarm426Model> page, @Param("stime") String stime, @Param("etime") String etime);

    //正在报警数据查询
    IPage<Alarm426Model> getAlarmingList(Page<Alarm426Model> page, @Param("stime") String stime, @Param("etime") String etime);
}
