package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.SbfjList;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.model.SbfjListModel;
import com.example.demo.device.model.YlghListModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface SbfjListService extends IBaseService<SbfjList> {

    IPage<SbfjListModel> querySbfjList(Page<SbfjListModel> page, String gdzcbh, String search);

}