package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.BydocList;
import com.example.demo.device.mapper.BydocListMapper;
import com.example.demo.device.model.BydocListModel;
import com.example.demo.device.service.BydocListService;
import org.springframework.stereotype.Service;

@Service
public class BydocListServiceImpl extends BaseServiceImpl<BydocListMapper, BydocList> implements BydocListService {


    public IPage<BydocListModel> queryBydocList(Page<BydocListModel> page, String gdzcbh, String search) {
        return baseMapper.queryBydocList(page, gdzcbh, search);
    }

}