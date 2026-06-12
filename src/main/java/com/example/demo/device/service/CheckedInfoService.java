package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.CheckedInfo;
import com.example.demo.device.model.CheckedInfoModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface CheckedInfoService extends IBaseService<CheckedInfo> {

    IPage<CheckedInfoModel> queryCheckedInfo(Page<CheckedInfoModel> page, String parentID, String search);

}