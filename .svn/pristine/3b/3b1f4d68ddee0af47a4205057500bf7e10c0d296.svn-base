package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsWorkChangeLL;
import com.example.demo.station.mapper.WsWorkChangeLLMapper;
import com.example.demo.station.model.WsWorkChangeLLModel;
import com.example.demo.station.service.WsWorkChangeLLService;
import org.springframework.stereotype.Service;

@Service
public class WsWorkChangeLLServiceImpl extends BaseServiceImpl<WsWorkChangeLLMapper, WsWorkChangeLL>
        implements WsWorkChangeLLService {
    @Override
    public IPage<WsWorkChangeLLModel> getWorkChangeList(Page<WsWorkChangeLLModel> page, String search) {
        return baseMapper.getWorkChangeList(page,search);
    }

    @Override
    public int getDevOkNUM(String gfid) {
        return baseMapper.getDevOkNUM(gfid);
    }

    @Override
    public int upWorkChangeLs(String laId) {
        return baseMapper.upWorkChangeLs(laId);
    }

    @Override
    public int upWorkChangeLTypeBylaid(String laId) {
        return baseMapper.upWorkChangeLTypeBylaid(laId);
    }
}
