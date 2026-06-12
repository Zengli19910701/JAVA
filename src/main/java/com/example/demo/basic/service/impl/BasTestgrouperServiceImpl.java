package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasTestgrouper;
import com.example.demo.basic.mapper.BasTestgrouperMapper;
import com.example.demo.basic.model.BasTestgroupModel;
import com.example.demo.basic.model.BasTestgrouperModel;
import com.example.demo.basic.service.BasTestgrouperService;
import org.springframework.stereotype.Service;

@Service
public class BasTestgrouperServiceImpl extends BaseServiceImpl<BasTestgrouperMapper,
        BasTestgrouper> implements BasTestgrouperService {
    @Override
    public IPage<BasTestgrouperModel> getPeopleByTGID(Page<BasTestgrouperModel> page, String tgid) {
        return baseMapper.getPeopleByTGID(page,tgid);
    }
}
