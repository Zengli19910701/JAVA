package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.aps.entity.ApsDht;
import com.example.demo.aps.mapper.ApsDhtMapper;
import com.example.demo.aps.service.IApsDhtService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

/**
 * @Description: APS_DHT
 * @Author: YANGKAIYUE
 * @Date:   2020-09-28
 * @Version: V1.0
 */
@Service

public class ApsDhtServiceImpl extends ServiceImpl<ApsDhtMapper, ApsDht> implements IApsDhtService {


    @Override
    public void InsertShipJson(ApsDht apsDht) {
        baseMapper.InsertShipJson(apsDht);
    }

    @Override
    public List<HashMap<String, Object>> SaveShowList() {
        return baseMapper.SaveShowList();
    }

    @Override
    public void updateWipPlan(HashMap<String, Object> map) {
        baseMapper.updateWipPlan(map);
    }
}
