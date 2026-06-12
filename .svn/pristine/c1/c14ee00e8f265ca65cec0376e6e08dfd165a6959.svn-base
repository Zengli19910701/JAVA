package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.GjjList;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.mapper.GjjListMapper;
import com.example.demo.device.mapper.YlghListMapper;
import com.example.demo.device.model.GjjListModel;
import com.example.demo.device.model.YlghListModel;
import com.example.demo.device.service.GjjListService;
import com.example.demo.device.service.YlghListService;
import org.springframework.stereotype.Service;

@Service
public class GjjListServiceImpl extends BaseServiceImpl<GjjListMapper, GjjList> implements GjjListService {


    public IPage<GjjListModel> queryGjjList(Page<GjjListModel> page, String gdzcbh, String search) {
        return baseMapper.queryGjjList(page, gdzcbh, search);
    }

}