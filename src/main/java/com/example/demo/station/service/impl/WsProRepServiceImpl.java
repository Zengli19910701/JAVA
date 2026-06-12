package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsProRep;
import com.example.demo.station.mapper.WsProRepMapper;
import com.example.demo.station.model.WsProRepModel;
import com.example.demo.station.service.WsProRepService;
import org.springframework.stereotype.Service;

@Service
public class WsProRepServiceImpl extends BaseServiceImpl<WsProRepMapper, WsProRep> implements WsProRepService {
    @Override
    public IPage<WsProRepModel> getProRepList(Page<WsProRepModel> page, String search) {
        return baseMapper.getProRepList(page,search);
    }
}
