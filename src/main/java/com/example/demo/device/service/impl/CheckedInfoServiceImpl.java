package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.CheckedHead;
import com.example.demo.device.entity.CheckedInfo;
import com.example.demo.device.mapper.CheckedHeadMapper;
import com.example.demo.device.mapper.CheckedInfoMapper;
import com.example.demo.device.model.CheckedHeadModel;
import com.example.demo.device.model.CheckedInfoModel;
import com.example.demo.device.service.CheckedHeadService;
import com.example.demo.device.service.CheckedInfoService;
import org.springframework.stereotype.Service;

@Service
public class CheckedInfoServiceImpl extends BaseServiceImpl<CheckedInfoMapper, CheckedInfo> implements CheckedInfoService {


    public IPage<CheckedInfoModel> queryCheckedInfo(Page<CheckedInfoModel> page, String parentID, String search) {
        return baseMapper.queryCheckedInfo(page, parentID, search);
    }

}