package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsProPause;
import com.example.demo.station.model.WsProPauseModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsProPauseService  extends IBaseService<WsProPause> {
    //任务暂停恢复信息列表
    IPage<WsProPauseModel> getProPauseList(Page<WsProPauseModel> page, String search);
}
