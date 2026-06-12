package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.SbfjList;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.mapper.SbfjListMapper;
import com.example.demo.device.mapper.YlghListMapper;
import com.example.demo.device.model.SbfjListModel;
import com.example.demo.device.model.YlghListModel;
import com.example.demo.device.service.SbfjListService;
import com.example.demo.device.service.YlghListService;
import org.springframework.stereotype.Service;

@Service
public class SbfjListServiceImpl extends BaseServiceImpl<SbfjListMapper, SbfjList> implements SbfjListService {


    public IPage<SbfjListModel> querySbfjList(Page<SbfjListModel> page, String gdzcbh, String search) {
        return baseMapper.querySbfjList(page, gdzcbh, search);
    }

}