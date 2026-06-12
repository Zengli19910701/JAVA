package com.example.demo.aps.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;

import com.example.demo.aps.mapper.ApsBomMapper;
import com.example.demo.aps.service.ApsBomService;
import com.example.demo.aps.entity.ApsBom;
import com.example.demo.aps.model.ApsBomEntryModel;
import com.example.demo.aps.model.ApsBomModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApsBomServiceImpl extends BaseServiceImpl<ApsBomMapper, ApsBom> implements ApsBomService {

    @Autowired
    ApsBomMapper apsbomMapper;

    public List<ApsBomModel> queryBomMiddleTreeList(String projectid) {
        return apsbomMapper.queryBomMiddleTreeList(projectid);
    }
    public List<String> QueryDistProject(){
        return apsbomMapper.QueryDistProject();
    };
    @Override
    public IPage<ApsBomModel> getBOMChildList(Page<ApsBomModel> page, String search, String fid) {
        return baseMapper.getBOMChildList(page,search,fid);
    }

    @Override
    public IPage<ApsBomEntryModel> getBOMPorcessList(Page<ApsBomEntryModel> page, String search, String fid) {
        return baseMapper.getBOMPorcessList(page,search,fid);
    }

}