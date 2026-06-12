package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsProDev;
import com.example.demo.station.mapper.WsProDevMapper;
import com.example.demo.station.model.WsProDevModel;
import com.example.demo.station.service.WsProDevService;
import org.springframework.stereotype.Service;

@Service
public class WsProDevServiceImpl  extends BaseServiceImpl<WsProDevMapper, WsProDev> implements WsProDevService {
    @Override
    public IPage<WsProDevModel> getProDevList(Page<WsProDevModel> page, String search) {
        return baseMapper.getProDevList(page,search);
    }
}
