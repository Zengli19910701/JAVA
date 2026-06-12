package com.example.demo.station.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsWorkChange;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsWorkChangeService extends IBaseService<WsWorkChange> {
    //批量更新交接班记录的下班时间
    int upWorkChanges(String gfId);

    //根据派工任务Id获取交接班记录2，反写到交接班记录表中
    void insWorkChangesByLaid(String laId);
}
