package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.mapper.WipProblemMapper;
import com.example.demo.production.model.WipProblemModel;
import com.example.demo.production.service.WipProblemService;
import com.example.demo.station.entity.WipProblem;
import org.springframework.stereotype.Service;

@Service
public class WipProblemServiceImpl extends BaseServiceImpl<WipProblemMapper, WipProblem> implements WipProblemService {
    //  问题反馈列表
    public IPage<WipProblemModel> queryProblemList(Page<WipProblemModel> page, String stateFlag, String search) {
        return baseMapper.queryProblemList(page, stateFlag, search);
    }

}