package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.aps.mapper.ApsScProductionOrderModelMapper;
import com.example.demo.aps.model.ApsDhtModel;
import com.example.demo.aps.model.ApsScProductionOrderModel;
;
import com.example.demo.aps.model.WipTaskGantModel;
import com.example.demo.aps.service.IApsScProductionOrderModelService;
import com.example.demo.basic.entity.Team;
import org.springframework.stereotype.Service;


import java.util.HashMap;
import java.util.List;

@Service
public class ApsScProductionOrderModelServiceImpl extends ServiceImpl<ApsScProductionOrderModelMapper,ApsScProductionOrderModel> implements IApsScProductionOrderModelService {



    @Override
    public List<ApsScProductionOrderModel> queryApsProducionOrder() {
        return baseMapper.queryApsProducionOrder();
    }

    @Override
    public List<HashMap<String, String>> getOrderDate(String orderid) {
        return baseMapper.getOrderDate(orderid);
    }

    @Override
    public List<ApsDhtModel> getDhtModel() {
        return baseMapper.getDhtModel();
    }

    @Override
    public List<WipTaskGantModel> getRouteByBom(int pcStateFlag) {
        return baseMapper.getRouteByBom( pcStateFlag );
    }

    @Override
    public Boolean teamEmptySelect() {
        return baseMapper.teamEmptySelect();
    }

    @Override
    public void insertTeamEmpty(Team team) {
        baseMapper.insertTeamEmpty(team);
    }
}




