package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.Maintain;
import com.example.demo.device.model.MaintainModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface MaintainService extends IBaseService<Maintain> {
    //  巡检信息列表
    IPage<MaintainModel> queryMaintainList(Page<MaintainModel> page, String deviceId, String search);

}