package com.example.demo.aps.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsBasDevPeople;
import com.example.demo.aps.model.ApsBasDevPeopleModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ApsBasDevPeopleService extends IBaseService<ApsBasDevPeople> {
    //根据设备编号获取绑定人员信息
    IPage<ApsBasDevPeopleModel> getPeopleByDevnum(Page<ApsBasDevPeopleModel> page, String devnum);
}
