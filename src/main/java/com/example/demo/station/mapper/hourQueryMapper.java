package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.FitterDispatchModel;
import com.example.demo.station.model.hourQueryModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface hourQueryMapper extends BaseMapper<OrdiniDiLavoro> {

    //查询页面所有数据
    List<hourQueryModel> getAllInfoList(@Param("fsearchModel") FSearchModel searchModel);

    int getTotal(@Param("fsearchModel") FSearchModel searchModel);

    String getSumhour(@Param("fsearchModel") FSearchModel searchModel);

    String starttime();

   // String endtime();


}
