package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsProSingle;
import com.example.demo.station.model.WsProSingleModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsProSingleService  extends IBaseService<WsProSingle> {
    //派工单件信息列表
    IPage<WsProSingleModel> getProSingleList(Page<WsProSingleModel> page,String search);
}
