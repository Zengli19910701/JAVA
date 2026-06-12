package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuWX;
import com.example.demo.production.mapper.ManuWXMapper;
import com.example.demo.production.model.ManuWXModel;
import com.example.demo.production.service.ManuWXService;
import org.springframework.stereotype.Service;

@Service
public class ManuWXServiceImpl extends BaseServiceImpl<ManuWXMapper,ManuWX> implements ManuWXService {
    @Override
    public IPage<ManuWXModel> getManuWXList(Page<ManuWXModel> page, String search, String deptcode) {
        return baseMapper.getManuWXList(page,search,deptcode);
    }

    @Override
    public IPage<ManuWXModel> getAllManuWXList(Page<ManuWXModel> page, String search) {
        return baseMapper.getAllManuWXList(page,search);
    }

}
