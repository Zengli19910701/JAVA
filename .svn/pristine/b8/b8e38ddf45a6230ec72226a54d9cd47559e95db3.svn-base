package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.WsWorkChangeLL;
import com.example.demo.station.model.WsWorkChangeLLModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WsWorkChangeLLService extends IBaseService<WsWorkChangeLL> {
    //  设备交接班信息列表
    IPage<WsWorkChangeLLModel> getWorkChangeList(Page<WsWorkChangeLLModel> page, String search);

    //获取设备班次未结束数量
    int getDevOkNUM( String gfid);

    //批量更新交接班记录3的下班时间
    int upWorkChangeLs(String laId);

    //批量更新交接班记录2的状态
    int upWorkChangeLTypeBylaid(String laId);
}
