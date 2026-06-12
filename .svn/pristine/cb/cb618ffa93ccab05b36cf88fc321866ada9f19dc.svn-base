package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsProDev;
import com.example.demo.station.model.WsProDevModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsProDevService extends IBaseService<WsProDev> {
    //工序设备领工信息列表
    IPage<WsProDevModel> getProDevList(Page<WsProDevModel> page,  String search);
}
