package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsDevChange;
import com.example.demo.station.mapper.WsDevChangeMapper;
import com.example.demo.station.model.WsDevChangeModel;
import com.example.demo.station.service.WsDevChangeService;
import org.springframework.stereotype.Service;

@Service
public class WsDevChangeServiceImpl extends BaseServiceImpl<WsDevChangeMapper, WsDevChange>
        implements WsDevChangeService {
    @Override
    public IPage<WsDevChangeModel> getDevChangeList(Page<WsDevChangeModel> page, String search) {
        return baseMapper.getDevChangeList(page,search);
    }

    @Override
    public String getMaxIdByma(String ma) {
        return baseMapper.getMaxIdByma(ma);
    }
}
