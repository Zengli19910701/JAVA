package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.BydocList;
import com.example.demo.device.entity.WxjlList;
import com.example.demo.device.mapper.BydocListMapper;
import com.example.demo.device.mapper.WxjlListMapper;
import com.example.demo.device.model.BydocListModel;
import com.example.demo.device.model.WxjlListModel;
import com.example.demo.device.service.BydocListService;
import com.example.demo.device.service.WxjlListService;
import org.springframework.stereotype.Service;

@Service
public class WxjlListServiceImpl extends BaseServiceImpl<WxjlListMapper, WxjlList> implements WxjlListService {


    public IPage<WxjlListModel> queryWxjlList(Page<WxjlListModel> page, String gdzcbh, String search) {
        return baseMapper.queryWxjlList(page, gdzcbh, search);
    }

}