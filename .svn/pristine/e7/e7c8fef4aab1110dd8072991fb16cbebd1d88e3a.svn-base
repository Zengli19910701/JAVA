package com.example.demo.station.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.mapper.hourFillMapper;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.hourQueryModel;
import com.example.demo.station.service.IhourFillService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class hourFillServiceImpl extends BaseServiceImpl<hourFillMapper, OrdiniDiLavoro> implements IhourFillService {

    @Override
    public List<hourQueryModel> getAllInfoList(FSearchModel searchModel) {
        return baseMapper.getAllInfoList(searchModel);
    }

    @Override
    public List<Map<String, Object>> seluser(@Param("maCodice") String maCodice) {
        return baseMapper.seluser(maCodice);
    }

    //    @Override
//    public int seluserid(@Param("di_nomina") String di_nomina){
//        return baseMapper.seluserid(di_nomina);
//    }


}
