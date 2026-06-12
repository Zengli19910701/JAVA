package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.FadocList;
import com.example.demo.device.model.FadocListModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface FadocListService extends IBaseService<FadocList> {

    IPage<FadocListModel> queryFadocList(Page<FadocListModel> page, String gdzcbh, String search);

}