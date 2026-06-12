package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsCheckMod;
import com.example.demo.station.model.WsCheckModModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsCheckModService extends IBaseService<WsCheckMod> {
    //  工序检验模板主表列表
    IPage<WsCheckModModel> getCheckModList(Page<WsCheckModModel> page,String search);
}
