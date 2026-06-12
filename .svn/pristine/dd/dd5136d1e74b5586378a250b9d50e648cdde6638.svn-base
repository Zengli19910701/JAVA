package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.BydocList;
import com.example.demo.device.model.BydocListModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BydocListService extends IBaseService<BydocList> {

    IPage<BydocListModel> queryBydocList(Page<BydocListModel> page, String gdzcbh, String search);

}