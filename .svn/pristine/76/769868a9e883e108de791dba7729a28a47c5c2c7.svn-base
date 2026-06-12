package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsProRep;
import com.example.demo.station.model.WsProRepModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsProRepService  extends IBaseService<WsProRep> {
    //报工单列表
    IPage<WsProRepModel> getProRepList(Page<WsProRepModel> page, String search);
}
