package com.example.demo.station.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsWorkChange;
import com.example.demo.station.mapper.WsWorkChangeMapper;
import com.example.demo.station.service.WsWorkChangeService;
import org.springframework.stereotype.Service;

@Service
public class WsWorkChangeServiceImpl   extends BaseServiceImpl<WsWorkChangeMapper, WsWorkChange>
        implements WsWorkChangeService {
    @Override
    public int upWorkChanges(String gfId) {
        return baseMapper.upWorkChanges(gfId);
    }

    @Override
    public void insWorkChangesByLaid(String laId) {
        baseMapper.insWorkChangesByLaid(laId);
    }
}
