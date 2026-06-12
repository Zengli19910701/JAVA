package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.CtwojdHead;
import com.example.demo.device.model.CtwojdHeadModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface CtwojdHeadService extends IBaseService<CtwojdHead> {

    IPage<CtwojdHeadModel> queryCtwojdHead(Page<CtwojdHeadModel> page, String gdzcbh, String search);

}