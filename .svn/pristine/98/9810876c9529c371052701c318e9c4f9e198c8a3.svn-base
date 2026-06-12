package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.entity.ApsBasShift;
import com.example.demo.aps.mapper.ApsBasShiftMapper;
import com.example.demo.aps.model.ApsBasShiftModel;
import com.example.demo.aps.service.ApsBasShiftService;
import org.springframework.stereotype.Service;

@Service
public class ApsBasShiftServiceImpl extends BaseServiceImpl<ApsBasShiftMapper, ApsBasShift> implements ApsBasShiftService {

     //  项目信息列表
     public IPage<ApsBasShiftModel> queryApsBasShiftList(Page<ApsBasShiftModel> page, String search)
    {
        return baseMapper.queryApsBasShiftList(page, search);
    }
}
