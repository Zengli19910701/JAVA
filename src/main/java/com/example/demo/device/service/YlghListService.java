package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.YlghList;
import com.example.demo.device.model.YlghListModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface YlghListService extends IBaseService<YlghList> {

    IPage<YlghListModel> queryYlghList(Page<YlghListModel> page, String gdzcbh, String search);

}