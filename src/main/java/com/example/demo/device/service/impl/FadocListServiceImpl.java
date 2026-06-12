package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.FadocList;
import com.example.demo.device.mapper.FadocListMapper;
import com.example.demo.device.model.FadocListModel;
import com.example.demo.device.service.FadocListService;
import org.springframework.stereotype.Service;

@Service
public class FadocListServiceImpl extends BaseServiceImpl<FadocListMapper, FadocList> implements FadocListService {


    public IPage<FadocListModel> queryFadocList(Page<FadocListModel> page, String gdzcbh, String search) {
        return baseMapper.queryFadocList(page, gdzcbh, search);
    }

}