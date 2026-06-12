package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsCheckModInfo;
import com.example.demo.station.model.WsCheckModInfoModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsCheckModInfoService extends IBaseService<WsCheckModInfo> {
    //  工序检验模板详细信息表列表
    IPage<WsCheckModInfoModel> getCheckModInfoList(Page<WsCheckModInfoModel> page, String search);
}
