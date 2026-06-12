package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsProCheck;
import com.example.demo.station.mapper.WsProCheckMapper;
import com.example.demo.station.model.WsProCheckModel;
import com.example.demo.station.service.WsProCheckService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class WsProCheckServiceImpl extends BaseServiceImpl<WsProCheckMapper, WsProCheck> implements WsProCheckService {
    @Override
    public IPage<WsProCheckModel> getProCheckList(Page<WsProCheckModel> page, String search) {
        return baseMapper.getProCheckList(page,search);
    }

    @Override
    public int getHGCountByBsId(String bsid) {
        return baseMapper.getHGCountByBsId(bsid);
    }

    @Override
    public int getUnCheckCountByBsId(String bsid) {
        return baseMapper.getUnCheckCountByBsId(bsid);
    }

    @Override
    public List<Map<String, Object>> getFirstCheckList(String laid, String osid) {
        return baseMapper.getFirstCheckList(laid,osid);
    }
}
