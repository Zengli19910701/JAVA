package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.hourQueryModel;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


public interface IhourFillService extends IBaseService<OrdiniDiLavoro> {

    //查询页面所有数据
    List<hourQueryModel> getAllInfoList(@Param("fsearchModel") FSearchModel searchModel);

    List<Map<String, Object>> seluser(@Param("maCodice") String maCodice);

    // int seluserid(@Param("di_nomina") String di_nomina);


}
