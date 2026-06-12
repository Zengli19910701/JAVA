package com.example.demo.check.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.check.entity.Unqualified;
import com.example.demo.check.mapper.UnqualifiedMapper;
import com.example.demo.check.model.UnqualifiedModel;
import com.example.demo.check.service.UnqualifiedService;
import org.springframework.stereotype.Service;

@Service
public class UnqualifiedServiceImpl extends BaseServiceImpl<UnqualifiedMapper, Unqualified> implements UnqualifiedService {

    //  未审理的不合格品列表
    public IPage<UnqualifiedModel> queryUnqualifiedList(Page<UnqualifiedModel> page, Integer stateFlag, String search) {
        return baseMapper.queryUnqualifiedList(page, stateFlag, search);
    }

}