package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.basic.mapper.BasDevPeopleMapper;
import com.example.demo.basic.model.BasDevPeopleModel;
import com.example.demo.basic.service.BasDevPeopleService;
import org.springframework.stereotype.Service;

@Service
public class BasDevPeopleServiceImpl extends BaseServiceImpl<BasDevPeopleMapper,
        BasDevPeople> implements BasDevPeopleService {
    @Override
    public IPage<BasDevPeopleModel> getPeopleByDevnum(Page<BasDevPeopleModel> page, String devnum) {
        return baseMapper.getPeopleByDevnum(page,devnum);
    }
}
