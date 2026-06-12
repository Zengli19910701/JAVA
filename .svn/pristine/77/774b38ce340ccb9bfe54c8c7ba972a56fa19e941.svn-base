package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsProPause;
import com.example.demo.station.mapper.WsProPauseMapper;
import com.example.demo.station.model.WsProPauseModel;
import com.example.demo.station.service.WsProPauseService;
import org.springframework.stereotype.Service;

@Service
public class WsProPauseServiceImpl  extends BaseServiceImpl<WsProPauseMapper, WsProPause> implements WsProPauseService {
    @Override
    public IPage<WsProPauseModel> getProPauseList(Page<WsProPauseModel> page, String search) {
        return baseMapper.getProPauseList(page,search);
    }
}
