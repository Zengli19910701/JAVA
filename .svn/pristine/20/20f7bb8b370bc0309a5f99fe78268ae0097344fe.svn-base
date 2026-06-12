package com.example.demo.station.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.mapper.hourQueryMapper;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.hourQueryModel;
import com.example.demo.station.service.IhourQueryService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class hourQueryServiceImpl extends BaseServiceImpl<hourQueryMapper, OrdiniDiLavoro> implements IhourQueryService {


    @Override
    public List<hourQueryModel> getAllInfoList(FSearchModel searchModel) {
        return baseMapper.getAllInfoList(searchModel);
    }

    @Override
    public int getTotal(@Param("fsearchModel") FSearchModel searchModel) {
        return baseMapper.getTotal(searchModel);
    }

    @Override
    public String getSumhour(@Param("fsearchModel") FSearchModel searchModel) {
        return baseMapper.getSumhour(searchModel);
    }

    @Override
    public String starttime() {
        return baseMapper.starttime();
    }

//    @Override
//    public String endtime() {
//        return baseMapper.endtime();
//    }

}
