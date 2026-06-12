package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.GjjList;
import com.example.demo.device.model.GjjListModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface GjjListService extends IBaseService<GjjList> {

    IPage<GjjListModel> queryGjjList(Page<GjjListModel> page, String gdzcbh, String search);

}