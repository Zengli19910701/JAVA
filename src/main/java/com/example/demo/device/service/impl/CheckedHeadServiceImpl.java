package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.BydocList;
import com.example.demo.device.entity.CheckedHead;
import com.example.demo.device.mapper.BydocListMapper;
import com.example.demo.device.mapper.CheckedHeadMapper;
import com.example.demo.device.model.BydocListModel;
import com.example.demo.device.model.CheckedHeadModel;
import com.example.demo.device.service.BydocListService;
import com.example.demo.device.service.CheckedHeadService;
import org.springframework.stereotype.Service;

@Service
public class CheckedHeadServiceImpl extends BaseServiceImpl<CheckedHeadMapper, CheckedHead> implements CheckedHeadService {


    public IPage<CheckedHeadModel> queryCheckedHead(Page<CheckedHeadModel> page, String gdzcbh, String search) {
        return baseMapper.queryCheckedHead(page, gdzcbh, search);
    }

}