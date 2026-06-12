package com.example.demo.dataAnalysis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.dataAnalysis.entity.ZDmodel;
import com.example.demo.dataAnalysis.model.ZDModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ZDModelMapper extends BaseMapper<ZDmodel> {
    List<ZDModel> getModelByshipID(@Param("shipid") String shipid);
}
