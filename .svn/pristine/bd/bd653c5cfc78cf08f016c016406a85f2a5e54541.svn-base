package com.example.demo.technology.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.technology.entity.BomMiddle;
import com.example.demo.technology.mapper.BomMiddleMapper;
import com.example.demo.technology.model.BomMiddleEntryModel;
import com.example.demo.technology.model.BomMiddleModel;
import com.example.demo.technology.service.BomMiddleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BomMiddleServiceImpl extends BaseServiceImpl<BomMiddleMapper, BomMiddle> implements BomMiddleService {

    @Autowired
    BomMiddleMapper bomMiddleMapper;

    public List<BomMiddleModel> queryBomMiddleTreeList(String fprojectid) {
        return bomMiddleMapper.queryBomMiddleTreeList(fprojectid);
    }

    @Override
    public IPage<BomMiddleModel> getBOMChildList(Page<BomMiddleModel> page, String search, String fid) {
        return baseMapper.getBOMChildList(page,search,fid);
    }

    @Override
    public IPage<BomMiddleEntryModel> getBOMPorcessList(Page<BomMiddleEntryModel> page, String search, String fid) {
        return baseMapper.getBOMPorcessList(page,search,fid);
    }

}