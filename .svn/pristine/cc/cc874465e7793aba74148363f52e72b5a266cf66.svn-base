package com.example.demo.station.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.hourQueryModel;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;


public interface IhourQueryService extends IBaseService<OrdiniDiLavoro> {

    //查询页面所有数据
    List<hourQueryModel> getAllInfoList(FSearchModel searchModel);

    int getTotal(@Param("fsearchModel") FSearchModel searchModel);

    String getSumhour(@Param("fsearchModel") FSearchModel searchModel);

    String starttime();

    //String endtime();


}
