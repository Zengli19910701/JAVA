package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.entity.ApsBasDevPeople;
import com.example.demo.aps.mapper.ApsBasDevPeopleMapper;
import com.example.demo.aps.model.ApsBasDevPeopleModel;
import com.example.demo.aps.service.ApsBasDevPeopleService;
import org.springframework.stereotype.Service;

@Service
public class ApsBasDevPeopleServiceImpl extends BaseServiceImpl<ApsBasDevPeopleMapper,
        ApsBasDevPeople> implements ApsBasDevPeopleService {
    @Override
    public IPage<ApsBasDevPeopleModel> getPeopleByDevnum(Page<ApsBasDevPeopleModel> page, String devnum) {
        return baseMapper.getPeopleByDevnum(page,devnum);
    }
}
