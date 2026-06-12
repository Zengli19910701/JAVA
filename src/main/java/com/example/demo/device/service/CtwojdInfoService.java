package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.CtwojdInfo;
import com.example.demo.device.model.CtwojdInfoModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface CtwojdInfoService extends IBaseService<CtwojdInfo> {

    IPage<CtwojdInfoModel> queryCtwojdInfo(Page<CtwojdInfoModel> page, String parentID, String search);

}