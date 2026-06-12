package com.example.demo.check.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.check.entity.Military;
import com.example.demo.check.mapper.MilitaryMapper;
import com.example.demo.check.service.MilitaryService;
import com.example.demo.production.entity.Package;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MilitaryServiceImpl extends BaseServiceImpl<MilitaryMapper, Military> implements MilitaryService {

    public IPage<Military> queryMilitaryList(Page<Military> page, List<String> idList, String search) {
        return baseMapper.queryMilitaryList(page, idList, search);
    }

    public Military getMilitaryInfo(String id) {
        return baseMapper.getMilitaryInfo(id);
    }

}