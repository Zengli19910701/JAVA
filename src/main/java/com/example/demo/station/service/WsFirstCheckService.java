package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsFirstCheck;
import com.example.demo.station.model.WsFirstCheckModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsFirstCheckService extends IBaseService<WsFirstCheck> {
    //首检自检表列表
    IPage<WsFirstCheckModel> getFirstCheckList(Page<WsFirstCheckModel> page, String search);
}
