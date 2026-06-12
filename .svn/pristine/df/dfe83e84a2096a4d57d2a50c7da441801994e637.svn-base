package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsCheckMod;
import com.example.demo.station.mapper.WsCheckModMapper;
import com.example.demo.station.model.WsCheckModModel;
import com.example.demo.station.service.WsCheckModService;
import org.springframework.stereotype.Service;

@Service
public class WsCheckModServiceImpl  extends BaseServiceImpl<WsCheckModMapper, WsCheckMod>
        implements WsCheckModService {
    @Override
    public IPage<WsCheckModModel> getCheckModList(Page<WsCheckModModel> page, String search) {
        return baseMapper.getCheckModList(page,search);
    }
}
