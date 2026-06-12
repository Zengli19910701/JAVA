package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsFirstCheck;
import com.example.demo.station.mapper.WsFirstCheckMapper;
import com.example.demo.station.model.WsFirstCheckModel;
import com.example.demo.station.service.WsFirstCheckService;
import org.springframework.stereotype.Service;

@Service
public class WsFirstCheckServiceImpl extends BaseServiceImpl<WsFirstCheckMapper, WsFirstCheck> implements WsFirstCheckService {
    @Override
    public IPage<WsFirstCheckModel> getFirstCheckList(Page<WsFirstCheckModel> page, String search) {
        return baseMapper.getFirstCheckList(page,search);
    }
}
