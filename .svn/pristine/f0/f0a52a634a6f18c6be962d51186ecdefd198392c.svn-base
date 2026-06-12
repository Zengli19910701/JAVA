package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.CtwojdHead;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.mapper.CtwojdHeadMapper;
import com.example.demo.device.mapper.YlghListMapper;
import com.example.demo.device.model.CtwojdHeadModel;
import com.example.demo.device.model.YlghListModel;
import com.example.demo.device.service.CtwojdHeadService;
import com.example.demo.device.service.YlghListService;
import org.springframework.stereotype.Service;

@Service
public class CtwojdHeadServiceImpl extends BaseServiceImpl<CtwojdHeadMapper, CtwojdHead> implements CtwojdHeadService {


    public IPage<CtwojdHeadModel> queryCtwojdHead(Page<CtwojdHeadModel> page, String gdzcbh, String search) {
        return baseMapper.queryCtwojdHead(page, gdzcbh, search);
    }

}