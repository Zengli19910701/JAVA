package com.example.demo.station.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.WsCheckModInfo;
import com.example.demo.station.mapper.WsCheckModInfoMapper;
import com.example.demo.station.model.WsCheckModInfoModel;
import com.example.demo.station.service.WsCheckModInfoService;
import org.springframework.stereotype.Service;

@Service
public class WsCheckModInfoServiceImpl extends BaseServiceImpl<WsCheckModInfoMapper, WsCheckModInfo>
        implements WsCheckModInfoService {
    @Override
    public IPage<WsCheckModInfoModel> getCheckModInfoList(Page<WsCheckModInfoModel> page, String search) {
        return baseMapper.getCheckModInfoList(page,search);
    }
}
