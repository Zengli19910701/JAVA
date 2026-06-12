package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.QxyghList;
import com.example.demo.device.model.QxyghListModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface QxyghListService extends IBaseService<QxyghList> {

    IPage<QxyghListModel> queryQxyghList(Page<QxyghListModel> page, String gdzcbh, String search);

}