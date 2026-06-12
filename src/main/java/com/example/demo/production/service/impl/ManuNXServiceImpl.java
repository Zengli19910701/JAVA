package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.ManuNX;
import com.example.demo.production.mapper.ManuNXMapper;
import com.example.demo.production.model.ManuNXModel;
import com.example.demo.production.service.ManuNXService;
import org.springframework.stereotype.Service;

@Service
public class ManuNXServiceImpl extends BaseServiceImpl<ManuNXMapper,ManuNX> implements ManuNXService {
    @Override
    public IPage<ManuNXModel> getManuNXList(Page<ManuNXModel> page, String search, String deptcode) {
        return baseMapper.getManuNXList(page,search,deptcode);
    }

    @Override
    public IPage<ManuNXModel> getManuNXEDList(Page<ManuNXModel> page, String search, String deptcode) {
        return baseMapper.getManuNXEDList(page,search,deptcode);
    }
}
