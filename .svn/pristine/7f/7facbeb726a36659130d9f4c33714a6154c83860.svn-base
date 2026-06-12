package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.WxjlList;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.mapper.WxjlListMapper;
import com.example.demo.device.mapper.YlghListMapper;
import com.example.demo.device.model.WxjlListModel;
import com.example.demo.device.model.YlghListModel;
import com.example.demo.device.service.WxjlListService;
import com.example.demo.device.service.YlghListService;
import org.springframework.stereotype.Service;

@Service
public class YlghListServiceImpl extends BaseServiceImpl<YlghListMapper, YlghList> implements YlghListService {


    public IPage<YlghListModel> queryYlghList(Page<YlghListModel> page, String gdzcbh, String search) {
        return baseMapper.queryYlghList(page, gdzcbh, search);
    }

}