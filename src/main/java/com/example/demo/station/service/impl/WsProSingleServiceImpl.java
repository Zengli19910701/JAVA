package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsProSingle;
import com.example.demo.station.mapper.WsProSingleMapper;
import com.example.demo.station.model.WsProSingleModel;
import com.example.demo.station.service.WsProSingleService;
import org.springframework.stereotype.Service;

@Service
public class WsProSingleServiceImpl extends BaseServiceImpl<WsProSingleMapper, WsProSingle>
        implements WsProSingleService {
    @Override
    public IPage<WsProSingleModel> getProSingleList(Page<WsProSingleModel> page, String search) {
        return baseMapper.getProSingleList(page,search);
    }
}
