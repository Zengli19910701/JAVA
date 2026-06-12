package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsDevChange;
import com.example.demo.station.model.WsDevChangeModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsDevChangeService extends IBaseService<WsDevChange> {
    //  设备交接班信息列表
    IPage<WsDevChangeModel> getDevChangeList(Page<WsDevChangeModel> page, String search);

    //获取最大班次Id
    String getMaxIdByma( String ma);
}
