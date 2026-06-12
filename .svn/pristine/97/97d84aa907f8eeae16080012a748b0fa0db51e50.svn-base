package com.example.demo.cargoDataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.cargoDataAnalysis.entity.AlarmShips;
import com.example.demo.cargoDataAnalysis.model.AlarmShipsModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AlarmShipsMapper extends BaseMapper<AlarmShips> {
    // 根据船名和起止时间查询所有报警数据
    IPage<AlarmShipsModel> getAlarmList(Page<AlarmShipsModel> page,  @Param("shipname") String shipname,
                                        @Param("stime") String stime, @Param("etime") String etime);
}
