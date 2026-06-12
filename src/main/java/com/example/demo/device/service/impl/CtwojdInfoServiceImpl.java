package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.CtwojdInfo;
import com.example.demo.device.mapper.CtwojdInfoMapper;
import com.example.demo.device.model.CtwojdInfoModel;
import com.example.demo.device.service.CtwojdInfoService;
import org.springframework.stereotype.Service;

@Service
public class CtwojdInfoServiceImpl extends BaseServiceImpl<CtwojdInfoMapper, CtwojdInfo> implements CtwojdInfoService {


    public IPage<CtwojdInfoModel> queryCtwojdInfo(Page<CtwojdInfoModel> page, String parentID, String search) {
        return baseMapper.queryCtwojdInfo(page, parentID, search);
    }

}