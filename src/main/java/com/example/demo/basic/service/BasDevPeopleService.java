package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.basic.model.BasDevPeopleModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasDevPeopleService extends IBaseService<BasDevPeople> {
    //根据设备编号获取绑定人员信息
    IPage<BasDevPeopleModel> getPeopleByDevnum(Page<BasDevPeopleModel> page, String devnum);
}
