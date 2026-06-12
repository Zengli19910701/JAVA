package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.QxyghList;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.mapper.QxyghListMapper;
import com.example.demo.device.mapper.YlghListMapper;
import com.example.demo.device.model.QxyghListModel;
import com.example.demo.device.model.YlghListModel;
import com.example.demo.device.service.QxyghListService;
import com.example.demo.device.service.YlghListService;
import org.springframework.stereotype.Service;

@Service
public class QxyghListServiceImpl extends BaseServiceImpl<QxyghListMapper, QxyghList> implements QxyghListService {


    public IPage<QxyghListModel> queryQxyghList(Page<QxyghListModel> page, String gdzcbh, String search) {
        return baseMapper.queryQxyghList(page, gdzcbh, search);
    }

}