package com.example.demo.dataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.dataAnalysis.entity.ZDShips;
import com.example.demo.dataAnalysis.model.ZDShipsModel;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface ZDShipsMapper extends BaseMapper<ZDShips>
{
    List<ZDShipsModel> getAllShips();
}
