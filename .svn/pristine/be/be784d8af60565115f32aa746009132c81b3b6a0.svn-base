package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.CheckedHead;
import com.example.demo.device.model.CheckedHeadModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface CheckedHeadService extends IBaseService<CheckedHead> {

    IPage<CheckedHeadModel> queryCheckedHead(Page<CheckedHeadModel> page, String gdzcbh, String search);

}